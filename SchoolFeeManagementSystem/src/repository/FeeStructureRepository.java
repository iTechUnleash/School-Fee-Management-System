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

import model.FeeStructure;

public class FeeStructureRepository {

    private static final String DATA_DIRECTORY = "data";
    private static final String FEE_STRUCTURES_FILE =
            "data/fee_structures.dat";

    private final List<FeeStructure> feeStructures;

    public FeeStructureRepository() {
        this.feeStructures = loadFeeStructures();
    }

    // ============================================================
    // SAVE
    // ============================================================

    public void save(FeeStructure feeStructure) {

        if (feeStructure == null) {
            throw new IllegalArgumentException(
                    "Fee structure cannot be null."
            );
        }

        if (feeStructures.stream()
                .anyMatch(existing ->
                        existing.getFeeId() != null
                                && existing.getFeeId()
                                .equals(feeStructure.getFeeId()))) {

            throw new IllegalArgumentException(
                    "Duplicate fee ID is not allowed."
            );
        }

        feeStructures.add(feeStructure);
        persistFeeStructures();
    }

    // ============================================================
    // FIND BY ID
    // ============================================================

    public Optional<FeeStructure> findById(String feeId) {

        if (feeId == null || feeId.trim().isEmpty()) {
            return Optional.empty();
        }

        return feeStructures.stream()
                .filter(fee ->
                        fee.getFeeId() != null)
                .filter(fee ->
                        fee.getFeeId().equals(feeId))
                .findFirst();
    }

    // ============================================================
    // FIND ALL
    // ============================================================

    public List<FeeStructure> findAll() {

        return Collections.unmodifiableList(
                new ArrayList<>(feeStructures)
        );
    }

    // ============================================================
    // FIND BY CATEGORY
    // ============================================================

    public List<FeeStructure> findByCategory(String feeCategory) {

        if (feeCategory == null
                || feeCategory.trim().isEmpty()) {

            return Collections.emptyList();
        }

        String searchTerm =
                feeCategory.trim().toLowerCase();

        return feeStructures.stream()
                .filter(fee ->
                        fee.getFeeCategory() != null)
                .filter(fee ->
                        fee.getFeeCategory()
                                .toLowerCase()
                                .contains(searchTerm))
                .collect(Collectors.toList());
    }

    // ============================================================
    // FIND BY PROGRAMME
    // ============================================================

    public List<FeeStructure> findByProgramme(String programme) {

        if (programme == null
                || programme.trim().isEmpty()) {

            return Collections.emptyList();
        }

        String searchTerm =
                programme.trim().toLowerCase();

        return feeStructures.stream()
                .filter(fee ->
                        fee.getProgramme() != null)
                .filter(fee ->
                        fee.getProgramme()
                                .toLowerCase()
                                .contains(searchTerm))
                .collect(Collectors.toList());
    }

    // ============================================================
    // FIND BY ACADEMIC YEAR
    // ============================================================

    public List<FeeStructure> findByAcademicYear(
            String academicYear) {

        if (academicYear == null
                || academicYear.trim().isEmpty()) {

            return Collections.emptyList();
        }

        String searchTerm =
                academicYear.trim().toLowerCase();

        return feeStructures.stream()
                .filter(fee ->
                        fee.getAcademicYear() != null)
                .filter(fee ->
                        fee.getAcademicYear()
                                .toLowerCase()
                                .equals(searchTerm))
                .collect(Collectors.toList());
    }

    // ============================================================
    // UPDATE
    // ============================================================

    public void update(FeeStructure updatedFeeStructure) {

        if (updatedFeeStructure == null) {
            throw new IllegalArgumentException(
                    "Updated fee structure cannot be null."
            );
        }

        Optional<FeeStructure> existingFeeStructure =
                findById(updatedFeeStructure.getFeeId());

        if (!existingFeeStructure.isPresent()) {
            throw new IllegalArgumentException(
                    "Fee structure not found for update."
            );
        }

        feeStructures.removeIf(fee ->
                fee.getFeeId()
                        .equals(updatedFeeStructure.getFeeId()));

        feeStructures.add(updatedFeeStructure);

        persistFeeStructures();
    }

    // ============================================================
    // DELETE
    // ============================================================

    public void delete(String feeId) {

        if (feeId == null || feeId.trim().isEmpty()) {
            return;
        }

        feeStructures.removeIf(fee ->
                fee.getFeeId().equals(feeId));

        persistFeeStructures();
    }

    // ============================================================
    // LOAD FEE STRUCTURES
    // ============================================================

    private List<FeeStructure> loadFeeStructures() {

        File file = new File(FEE_STRUCTURES_FILE);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (
                ObjectInputStream in =
                        new ObjectInputStream(
                                new FileInputStream(file))
        ) {

            Object object = in.readObject();

            if (object instanceof List<?>) {

                List<?> loadedList =
                        (List<?>) object;

                List<FeeStructure> loadedFeeStructures =
                        new ArrayList<>();

                for (Object item : loadedList) {

                    if (item instanceof FeeStructure) {

                        loadedFeeStructures.add(
                                (FeeStructure) item
                        );
                    }
                }

                return loadedFeeStructures;
            }

        } catch (
                IOException |
                ClassNotFoundException e
        ) {

            return new ArrayList<>();
        }

        return new ArrayList<>();
    }

    // ============================================================
    // PERSIST FEE STRUCTURES
    // ============================================================

    private void persistFeeStructures() {

        File directory =
                new File(DATA_DIRECTORY);

        if (!directory.exists()) {

            boolean created =
                    directory.mkdirs();

            if (!created) {

                throw new IllegalStateException(
                        "Could not create data directory."
                );
            }
        }

        try (
                ObjectOutputStream out =
                        new ObjectOutputStream(
                                new FileOutputStream(
                                        FEE_STRUCTURES_FILE))
        ) {

            out.writeObject(
                    new ArrayList<>(feeStructures)
            );

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Unable to store fee structures.",
                    e
            );
        }
    }
}