package service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import exception.FeeStructureValidationException;
import model.FeeStructure;
import repository.FeeStructureRepository;

public class FeeStructureService {

    private final FeeStructureRepository feeStructureRepository;

    public FeeStructureService(
            FeeStructureRepository feeStructureRepository) {

        this.feeStructureRepository = feeStructureRepository;
    }

    // ============================================================
    // CREATE FEE STRUCTURE
    // ============================================================

    public void createFeeStructure(
            FeeStructure feeStructure)
            throws FeeStructureValidationException {

        validateFeeStructure(feeStructure);

        feeStructureRepository.save(feeStructure);
    }

    // ============================================================
    // FIND BY ID
    // ============================================================

    public Optional<FeeStructure> findFeeStructureById(
            String feeId) {

        return feeStructureRepository.findById(feeId);
    }

    // ============================================================
    // GET ALL
    // ============================================================

    public List<FeeStructure> getAllFeeStructures() {

        return feeStructureRepository.findAll();
    }

    // ============================================================
    // SEARCH BY CATEGORY
    // ============================================================

    public List<FeeStructure> searchByCategory(
            String feeCategory) {

        return feeStructureRepository
                .findByCategory(feeCategory);
    }

    // ============================================================
    // SEARCH BY PROGRAMME
    // ============================================================

    public List<FeeStructure> searchByProgramme(
            String programme) {

        return feeStructureRepository
                .findByProgramme(programme);
    }

    // ============================================================
    // SEARCH BY ACADEMIC YEAR
    // ============================================================

    public List<FeeStructure> searchByAcademicYear(
            String academicYear) {

        return feeStructureRepository
                .findByAcademicYear(academicYear);
    }

    // ============================================================
    // UPDATE
    // ============================================================

    public void updateFeeStructure(
            FeeStructure feeStructure)
            throws FeeStructureValidationException {

        validateFeeStructure(feeStructure);

        feeStructureRepository.update(feeStructure);
    }

    // ============================================================
    // DELETE
    // ============================================================

    public void deleteFeeStructure(
            String feeId)
            throws FeeStructureValidationException {

        if (feeId == null || feeId.trim().isEmpty()) {

            throw new FeeStructureValidationException(
                    "Fee ID is required."
            );
        }

        feeStructureRepository.delete(feeId.trim());
    }

    // ============================================================
    // VALIDATION
    // ============================================================

    private void validateFeeStructure(
            FeeStructure feeStructure)
            throws FeeStructureValidationException {

        if (feeStructure == null) {

            throw new FeeStructureValidationException(
                    "Fee structure is required."
            );
        }

        if (feeStructure.getFeeId() == null
                || feeStructure.getFeeId().trim().isEmpty()) {

            throw new FeeStructureValidationException(
                    "Fee ID is required."
            );
        }

        if (feeStructure.getFeeCategory() == null
                || feeStructure.getFeeCategory().trim().isEmpty()) {

            throw new FeeStructureValidationException(
                    "Fee category is required."
            );
        }

        if (feeStructure.getProgramme() == null
                || feeStructure.getProgramme().trim().isEmpty()) {

            throw new FeeStructureValidationException(
                    "Programme is required."
            );
        }

        if (feeStructure.getDepartment() == null
                || feeStructure.getDepartment().trim().isEmpty()) {

            throw new FeeStructureValidationException(
                    "Department is required."
            );
        }

        if (feeStructure.getAcademicLevel() == null
                || feeStructure.getAcademicLevel().trim().isEmpty()) {

            throw new FeeStructureValidationException(
                    "Academic level is required."
            );
        }

        if (feeStructure.getAcademicYear() == null
                || feeStructure.getAcademicYear().trim().isEmpty()) {

            throw new FeeStructureValidationException(
                    "Academic year is required."
            );
        }

        if (feeStructure.getSemester() == null
                || feeStructure.getSemester().trim().isEmpty()) {

            throw new FeeStructureValidationException(
                    "Semester is required."
            );
        }

        if (feeStructure.getAmountRequired() <= 0) {

            throw new FeeStructureValidationException(
                    "Amount required must be greater than zero."
            );
        }

        if (feeStructure.getPaymentDeadline() == null) {

            throw new FeeStructureValidationException(
                    "Payment deadline is required."
            );
        }

        if (feeStructure.getPaymentDeadline()
                .isBefore(LocalDate.now())) {

            throw new FeeStructureValidationException(
                    "Payment deadline cannot be in the past."
            );
        }

        // --------------------------------------------------------
        // Trim text fields
        // --------------------------------------------------------

        feeStructure.setFeeId(
                feeStructure.getFeeId().trim());

        feeStructure.setFeeCategory(
                feeStructure.getFeeCategory().trim());

        feeStructure.setProgramme(
                feeStructure.getProgramme().trim());

        feeStructure.setDepartment(
                feeStructure.getDepartment().trim());

        feeStructure.setAcademicLevel(
                feeStructure.getAcademicLevel().trim());

        feeStructure.setAcademicYear(
                feeStructure.getAcademicYear().trim());

        feeStructure.setSemester(
                feeStructure.getSemester().trim());
    }
}