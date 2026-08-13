package repository;

import model.FeeAssignment;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Repository responsible for persistent storage and retrieval of FeeAssignment records.
 *
 * Fee assignments are stored using Java object serialization in:
 * data/fee_assignments.dat
 */
public class FeeAssignmentRepository {

    private static final String DATA_FILE = "data/fee_assignments.dat";

    private final List<FeeAssignment> feeAssignments;

    /**
     * Creates the repository and loads existing fee assignments from storage.
     */
    public FeeAssignmentRepository() {
        this.feeAssignments = loadFeeAssignments();
    }

    /**
     * Saves a new fee assignment.
     *
     * @param feeAssignment the fee assignment to save
     * @throws IllegalArgumentException if the assignment is null
     * @throws IllegalArgumentException if the assignment ID already exists
     */
    public void save(FeeAssignment feeAssignment) {
        if (feeAssignment == null) {
            throw new IllegalArgumentException("Fee assignment cannot be null.");
        }

        if (findById(feeAssignment.getAssignmentId()).isPresent()) {
            throw new IllegalArgumentException(
                    "Fee assignment with ID " + feeAssignment.getAssignmentId() + " already exists."
            );
        }

        feeAssignments.add(feeAssignment);
        saveFeeAssignments();
    }

    /**
     * Finds a fee assignment by its assignment ID.
     *
     * @param assignmentId the assignment ID
     * @return the matching assignment, if found
     */
    public Optional<FeeAssignment> findById(String assignmentId) {
        if (assignmentId == null || assignmentId.trim().isEmpty()) {
            return Optional.empty();
        }

        return feeAssignments.stream()
                .filter(assignment ->
                        assignmentId.equalsIgnoreCase(assignment.getAssignmentId()))
                .findFirst();
    }

    /**
     * Returns all fee assignments.
     *
     * @return an unmodifiable list of assignments
     */
    public List<FeeAssignment> findAll() {
        return Collections.unmodifiableList(
                new ArrayList<>(feeAssignments)
        );
    }

    /**
     * Finds all fee assignments belonging to a particular student.
     *
     * @param studentId the student ID
     * @return matching fee assignments
     */
    public List<FeeAssignment> findByStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return Collections.emptyList();
        }

        return Collections.unmodifiableList(
                feeAssignments.stream()
                        .filter(assignment ->
                                studentId.equalsIgnoreCase(assignment.getStudentId()))
                        .collect(Collectors.toList())
        );
    }

    /**
     * Finds all fee assignments associated with a particular fee structure.
     *
     * @param feeStructureId the fee structure ID
     * @return matching fee assignments
     */
    public List<FeeAssignment> findByFeeStructureId(String feeStructureId) {
        if (feeStructureId == null || feeStructureId.trim().isEmpty()) {
            return Collections.emptyList();
        }

        return Collections.unmodifiableList(
                feeAssignments.stream()
                        .filter(assignment ->
                                feeStructureId.equalsIgnoreCase(
                                        assignment.getFeeStructureId()))
                        .collect(Collectors.toList())
        );
    }

    /**
     * Updates an existing fee assignment.
     *
     * @param updatedFeeAssignment the updated assignment
     * @throws IllegalArgumentException if the assignment is null
     * @throws IllegalArgumentException if the assignment does not exist
     */
    public void update(FeeAssignment updatedFeeAssignment) {
        if (updatedFeeAssignment == null) {
            throw new IllegalArgumentException(
                    "Updated fee assignment cannot be null."
            );
        }

        Optional<FeeAssignment> existingAssignment =
                findById(updatedFeeAssignment.getAssignmentId());

        if (existingAssignment.isEmpty()) {
            throw new IllegalArgumentException(
                    "Fee assignment with ID "
                            + updatedFeeAssignment.getAssignmentId()
                            + " does not exist."
            );
        }

        int index = feeAssignments.indexOf(existingAssignment.get());

        if (index == -1) {
            throw new IllegalArgumentException(
                    "Unable to locate fee assignment for update."
            );
        }

        feeAssignments.set(index, updatedFeeAssignment);
        saveFeeAssignments();
    }

    /**
     * Deletes a fee assignment by assignment ID.
     *
     * @param assignmentId the assignment ID
     * @return true if an assignment was deleted, false otherwise
     */
    public boolean delete(String assignmentId) {
        Optional<FeeAssignment> existingAssignment =
                findById(assignmentId);

        if (existingAssignment.isEmpty()) {
            return false;
        }

        feeAssignments.remove(existingAssignment.get());
        saveFeeAssignments();
        return true;
    }

    /**
     * Loads fee assignments from the serialized data file.
     *
     * @return loaded assignments, or an empty list if no data exists
     */
    @SuppressWarnings("unchecked")
    private List<FeeAssignment> loadFeeAssignments() {
        File file = new File(DATA_FILE);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream inputStream =
                     new ObjectInputStream(new FileInputStream(file))) {

            Object data = inputStream.readObject();

            if (data instanceof List<?>) {
                List<?> loadedItems = (List<?>) data;
                List<FeeAssignment> loadedAssignments = new ArrayList<>();

                for (Object item : loadedItems) {
                    if (item instanceof FeeAssignment) {
                        loadedAssignments.add((FeeAssignment) item);
                    }
                }

                return loadedAssignments;
            }

        } catch (EOFException e) {
            return new ArrayList<>();

        } catch (IOException | ClassNotFoundException e) {
            System.err.println(
                    "Warning: Unable to load fee assignments: "
                            + e.getMessage()
            );
        }

        return new ArrayList<>();
    }

    /**
     * Persists all current fee assignments to disk.
     */
    private void saveFeeAssignments() {
        File file = new File(DATA_FILE);
        File parentDirectory = file.getParentFile();

        if (parentDirectory != null && !parentDirectory.exists()) {
            parentDirectory.mkdirs();
        }

        try (ObjectOutputStream outputStream =
                     new ObjectOutputStream(new FileOutputStream(file))) {

            outputStream.writeObject(new ArrayList<>(feeAssignments));
            outputStream.flush();

        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to save fee assignments: "
                            + e.getMessage(),
                    e
            );
        }
    }
}