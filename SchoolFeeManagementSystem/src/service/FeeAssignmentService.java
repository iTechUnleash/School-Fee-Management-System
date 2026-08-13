package service;

import exception.StudentValidationException;
import model.FeeAssignment;
import model.FeeStructure;
import model.Student;
import repository.FeeAssignmentRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class FeeAssignmentService {

    private final FeeAssignmentRepository feeAssignmentRepository;
    private final StudentService studentService;
    private final FeeStructureService feeStructureService;

    public FeeAssignmentService(
            FeeAssignmentRepository feeAssignmentRepository,
            StudentService studentService,
            FeeStructureService feeStructureService) {

        this.feeAssignmentRepository = feeAssignmentRepository;
        this.studentService = studentService;
        this.feeStructureService = feeStructureService;
    }

    // ============================================================
    // CREATE FEE ASSIGNMENT
    // ============================================================

    public void assignFee(
            String assignmentId,
            String studentId,
            String feeStructureId,
            double additionalCharges,
            double discount)
            throws StudentValidationException {

        validateAssignmentInput(
                assignmentId,
                studentId,
                feeStructureId,
                additionalCharges,
                discount
        );

        // --------------------------------------------------------
        // Verify student exists
        // --------------------------------------------------------

        Optional<Student> student =
                studentService.findStudentById(studentId.trim());

        if (student.isEmpty()) {
            throw new StudentValidationException(
                    "Student with ID "
                            + studentId.trim()
                            + " does not exist."
            );
        }

        // --------------------------------------------------------
        // Verify fee structure exists
        // --------------------------------------------------------

        Optional<FeeStructure> feeStructure =
                feeStructureService.findFeeStructureById(
                        feeStructureId.trim()
                );

        if (feeStructure.isEmpty()) {
            throw new StudentValidationException(
                    "Fee structure with ID "
                            + feeStructureId.trim()
                            + " does not exist."
            );
        }

        FeeStructure selectedFeeStructure = feeStructure.get();

        // --------------------------------------------------------
        // Validate programme and academic level compatibility
        // --------------------------------------------------------

        String studentProgramme = student.get().getProgramme();
        String studentLevel = student.get().getLevel();

        String feeProgramme = selectedFeeStructure.getProgramme();
        String feeLevel = selectedFeeStructure.getAcademicLevel();

        if (!studentProgramme.equalsIgnoreCase(feeProgramme)) {
            throw new StudentValidationException(
                    "Fee structure programme does not match the student's programme."
            );
        }

        if (!studentLevel.equalsIgnoreCase(feeLevel)) {
            throw new StudentValidationException(
                    "Fee structure academic level does not match the student's level."
            );
        }

        // --------------------------------------------------------
        // Create assignment
        // --------------------------------------------------------

        FeeAssignment feeAssignment = new FeeAssignment(
                assignmentId.trim(),
                studentId.trim(),
                feeStructureId.trim(),
                selectedFeeStructure.getAmountRequired(),
                additionalCharges,
                discount,
                LocalDate.now()
        );

        feeAssignmentRepository.save(feeAssignment);
    }

    // ============================================================
    // FIND BY ID
    // ============================================================

    public Optional<FeeAssignment> findAssignmentById(
            String assignmentId) {

        return feeAssignmentRepository.findById(assignmentId);
    }

    // ============================================================
    // GET ALL
    // ============================================================

    public List<FeeAssignment> getAllAssignments() {

        return feeAssignmentRepository.findAll();
    }

    // ============================================================
    // SEARCH BY STUDENT
    // ============================================================

    public List<FeeAssignment> getAssignmentsByStudentId(
            String studentId) {

        return feeAssignmentRepository.findByStudentId(studentId);
    }

    // ============================================================
    // SEARCH BY FEE STRUCTURE
    // ============================================================

    public List<FeeAssignment> getAssignmentsByFeeStructureId(
            String feeStructureId) {

        return feeAssignmentRepository
                .findByFeeStructureId(feeStructureId);
    }

    // ============================================================
    // UPDATE
    // ============================================================

    public void updateAssignment(
            FeeAssignment feeAssignment)
            throws StudentValidationException {

        validateExistingAssignment(feeAssignment);

        feeAssignmentRepository.update(feeAssignment);
    }

    // ============================================================
    // DELETE
    // ============================================================

    public void deleteAssignment(
            String assignmentId)
            throws StudentValidationException {

        if (isBlank(assignmentId)) {
            throw new StudentValidationException(
                    "Assignment ID is required."
            );
        }

        feeAssignmentRepository.delete(assignmentId.trim());
    }

    // ============================================================
    // VALIDATION FOR NEW ASSIGNMENT
    // ============================================================

    private void validateAssignmentInput(
            String assignmentId,
            String studentId,
            String feeStructureId,
            double additionalCharges,
            double discount)
            throws StudentValidationException {

        if (isBlank(assignmentId)) {
            throw new StudentValidationException(
                    "Assignment ID is required."
            );
        }

        if (isBlank(studentId)) {
            throw new StudentValidationException(
                    "Student ID is required."
            );
        }

        if (isBlank(feeStructureId)) {
            throw new StudentValidationException(
                    "Fee structure ID is required."
            );
        }

        if (additionalCharges < 0) {
            throw new StudentValidationException(
                    "Additional charges cannot be negative."
            );
        }

        if (discount < 0) {
            throw new StudentValidationException(
                    "Discount cannot be negative."
            );
        }
    }

    // ============================================================
    // VALIDATE EXISTING ASSIGNMENT
    // ============================================================

    private void validateExistingAssignment(
            FeeAssignment feeAssignment)
            throws StudentValidationException {

        if (feeAssignment == null) {
            throw new StudentValidationException(
                    "Fee assignment is required."
            );
        }

        if (isBlank(feeAssignment.getAssignmentId())) {
            throw new StudentValidationException(
                    "Assignment ID is required."
            );
        }

        if (isBlank(feeAssignment.getStudentId())) {
            throw new StudentValidationException(
                    "Student ID is required."
            );
        }

        if (isBlank(feeAssignment.getFeeStructureId())) {
            throw new StudentValidationException(
                    "Fee structure ID is required."
            );
        }

        if (feeAssignment.getBaseAmount() <= 0) {
            throw new StudentValidationException(
                    "Base amount must be greater than zero."
            );
        }

        if (feeAssignment.getAdditionalCharges() < 0) {
            throw new StudentValidationException(
                    "Additional charges cannot be negative."
            );
        }

        if (feeAssignment.getDiscount() < 0) {
            throw new StudentValidationException(
                    "Discount cannot be negative."
            );
        }

        if (feeAssignment.getDiscount()
                > feeAssignment.getBaseAmount()
                + feeAssignment.getAdditionalCharges()) {

            throw new StudentValidationException(
                    "Discount cannot exceed the total amount before discount."
            );
        }

        if (feeAssignment.getAssignmentDate() == null) {
            throw new StudentValidationException(
                    "Assignment date is required."
            );
        }

        // Trim the textual identifiers.
        feeAssignment.setAssignmentId(
                feeAssignment.getAssignmentId().trim());

        feeAssignment.setStudentId(
                feeAssignment.getStudentId().trim());

        feeAssignment.setFeeStructureId(
                feeAssignment.getFeeStructureId().trim());
    }

    // ============================================================
    // UTILITY
    // ============================================================

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}