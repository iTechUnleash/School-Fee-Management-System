package service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import exception.StudentValidationException;
import model.Student;
import repository.StudentRepository;

public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void registerStudent(Student student) throws StudentValidationException {
        validateStudent(student);
        studentRepository.save(student);
    }

    public Optional<Student> findStudentById(String studentId) {
        return studentRepository.findById(studentId);
    }

    public List<Student> searchStudentsByName(String name) {
        return studentRepository.findByName(name);
    }

    public List<Student> searchStudents(String searchTerm) {
        return studentRepository.search(searchTerm);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public void updateStudent(Student student) throws StudentValidationException {
        validateStudent(student);
        studentRepository.update(student);
    }

    public void deleteStudent(String studentId) throws StudentValidationException {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new StudentValidationException("Student ID is required.");
        }

        studentRepository.delete(studentId.trim());
    }

    private void validateStudent(Student student) throws StudentValidationException {
        if (student == null) {
            throw new StudentValidationException("Student is required.");
        }

        if (student.getStudentId() == null || student.getStudentId().trim().isEmpty()) {
            throw new StudentValidationException("Student ID is required.");
        }
        if (student.getFullName() == null || student.getFullName().trim().isEmpty()) {
            throw new StudentValidationException("Full name is required.");
        }
        if (student.getGender() == null || student.getGender().trim().isEmpty()) {
            throw new StudentValidationException("Gender is required.");
        }
        if (student.getDateOfBirth() == null) {
            throw new StudentValidationException("Date of birth is required.");
        }
        if (student.getDateOfBirth().isAfter(LocalDate.now())) {
            throw new StudentValidationException("Date of birth cannot be in the future.");
        }
        if (isBlank(student.getProgramme())) {
            throw new StudentValidationException("Programme is required.");
        }
        if (isBlank(student.getDepartment())) {
            throw new StudentValidationException("Department is required.");
        }
        if (isBlank(student.getLevel())) {
            throw new StudentValidationException("Level is required.");
        }
        if (isBlank(student.getEmailAddress())) {
            throw new StudentValidationException("Email address is required.");
        }
        if (isBlank(student.getTelephoneNumber())) {
            throw new StudentValidationException("Telephone number is required.");
        }
        if (student.getGuardianName() == null || student.getGuardianName().trim().isEmpty()) {
            throw new StudentValidationException("Guardian name is required.");
        }
        if (student.getGuardianContact() == null || student.getGuardianContact().trim().isEmpty()) {
            throw new StudentValidationException("Guardian contact is required.");
        }
        if (isBlank(student.getAcademicStatus())) {
            throw new StudentValidationException("Academic status is required.");
        }

        student.setStudentId(student.getStudentId().trim());
        student.setFullName(student.getFullName().trim());
        student.setGender(student.getGender().trim());
        student.setProgramme(student.getProgramme().trim());
        student.setDepartment(student.getDepartment().trim());
        student.setLevel(student.getLevel().trim());
        student.setEmailAddress(student.getEmailAddress().trim());
        student.setTelephoneNumber(student.getTelephoneNumber().trim());
        student.setGuardianName(student.getGuardianName().trim());
        student.setGuardianContact(student.getGuardianContact().trim());
        student.setAcademicStatus(student.getAcademicStatus().trim());
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
