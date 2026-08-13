package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Records a fee structure assigned to one student.
 *
 * <p>Each record is kept separate from {@link FeeStructure} so it can form
 * part of the student's fee-assignment history. The base amount is captured
 * at assignment time, preventing a later fee-structure change from altering
 * an already assigned amount.</p>
 */
public class FeeAssignment implements Serializable {
    private static final long serialVersionUID = 1L;

    private String assignmentId;
    private String studentId;
    private String feeStructureId;
    private double baseAmount;
    private double additionalCharges;
    private double discount;
    private LocalDate assignmentDate;

    public FeeAssignment() {
    }

    public FeeAssignment(
            String assignmentId,
            String studentId,
            String feeStructureId,
            double baseAmount,
            double additionalCharges,
            double discount,
            LocalDate assignmentDate) {

        this.assignmentId = assignmentId;
        this.studentId = studentId;
        this.feeStructureId = feeStructureId;
        this.baseAmount = baseAmount;
        this.additionalCharges = additionalCharges;
        this.discount = discount;
        this.assignmentDate = assignmentDate;
    }

    public String getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(String assignmentId) {
        this.assignmentId = assignmentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getFeeStructureId() {
        return feeStructureId;
    }

    public void setFeeStructureId(String feeStructureId) {
        this.feeStructureId = feeStructureId;
    }

    public double getBaseAmount() {
        return baseAmount;
    }

    public void setBaseAmount(double baseAmount) {
        this.baseAmount = baseAmount;
    }

    public double getAdditionalCharges() {
        return additionalCharges;
    }

    public void setAdditionalCharges(double additionalCharges) {
        this.additionalCharges = additionalCharges;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public LocalDate getAssignmentDate() {
        return assignmentDate;
    }

    public void setAssignmentDate(LocalDate assignmentDate) {
        this.assignmentDate = assignmentDate;
    }

    public double getTotalAmountPayable() {
        return baseAmount + additionalCharges - discount;
    }

    @Override
    public String toString() {
        return "FeeAssignment{" +
                "assignmentId='" + assignmentId + '\'' +
                ", studentId='" + studentId + '\'' +
                ", feeStructureId='" + feeStructureId + '\'' +
                ", baseAmount=" + baseAmount +
                ", additionalCharges=" + additionalCharges +
                ", discount=" + discount +
                ", totalAmountPayable=" + getTotalAmountPayable() +
                ", assignmentDate=" + assignmentDate +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        FeeAssignment that = (FeeAssignment) object;
        return Objects.equals(assignmentId, that.assignmentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(assignmentId);
    }
}
