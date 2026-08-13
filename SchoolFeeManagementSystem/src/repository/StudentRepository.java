package repository;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import model.Student;

public class StudentRepository {
    private static final String DATA_DIRECTORY = "data";
    private static final String STUDENTS_FILE = "data/students.dat";

    private final List<Student> students;

    public StudentRepository() {
        this.students = loadStudents();
    }

    public void save(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }

        if (students.stream().anyMatch(existing -> existing.getStudentId().equals(student.getStudentId()))) {
            throw new IllegalArgumentException("Duplicate student ID is not allowed.");
        }

        students.add(student);
        persistStudents();
    }

    public Optional<Student> findById(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return Optional.empty();
        }

        return students.stream()
                .filter(student -> student.getStudentId() != null)
                .filter(student -> student.getStudentId().equals(studentId))
                .findFirst();
    }

    public List<Student> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(students));
    }

    public List<Student> findByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return Collections.emptyList();
        }

        String searchTerm = name.trim().toLowerCase();
        return students.stream()
                .filter(student -> student.getFullName() != null)
                .filter(student -> student.getFullName().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }

    public List<Student> search(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return Collections.emptyList();
        }

        String term = searchTerm.trim().toLowerCase();
        return students.stream()
                .filter(student -> contains(student.getStudentId(), term)
                        || contains(student.getFullName(), term)
                        || contains(student.getGender(), term)
                        || contains(student.getProgramme(), term)
                        || contains(student.getDepartment(), term)
                        || contains(student.getLevel(), term)
                        || contains(student.getEmailAddress(), term)
                        || contains(student.getTelephoneNumber(), term)
                        || contains(student.getGuardianName(), term)
                        || contains(student.getGuardianContact(), term)
                        || contains(student.getAcademicStatus(), term))
                .collect(Collectors.toList());
    }

    private boolean contains(String value, String term) {
        return value != null && value.toLowerCase().contains(term);
    }

    public void update(Student updatedStudent) {
        if (updatedStudent == null) {
            throw new IllegalArgumentException("Updated student cannot be null.");
        }

        Optional<Student> existingStudent = findById(updatedStudent.getStudentId());
        if (!existingStudent.isPresent()) {
            throw new IllegalArgumentException("Student not found for update.");
        }

        students.removeIf(student -> student.getStudentId().equals(updatedStudent.getStudentId()));
        students.add(updatedStudent);
        persistStudents();
    }

    public void delete(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return;
        }

        students.removeIf(student -> student.getStudentId().equals(studentId));
        persistStudents();
    }

    private List<Student> loadStudents() {
        File file = new File(STUDENTS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            Object object = in.readObject();
            if (object instanceof List<?>) {
                List<?> loadedList = (List<?>) object;
                List<Student> loadedStudents = new ArrayList<>();
                for (Object item : loadedList) {
                    if (item instanceof Student) {
                        loadedStudents.add((Student) item);
                    }
                }
                return loadedStudents;
            }
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }

        return new ArrayList<>();
    }

    private void persistStudents() {
        File directory = new File(DATA_DIRECTORY);
        if (!directory.exists()) {
            boolean created = directory.mkdirs();
            if (!created) {
                throw new IllegalStateException("Could not create data directory.");
            }
        }

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(STUDENTS_FILE))) {
            out.writeObject(new ArrayList<>(students));
        } catch (IOException e) {
            throw new IllegalStateException("Unable to store students.", e);
        }
    }
}
