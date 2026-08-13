package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Defines a fee charge for a specific academic programme, level, year, and semester.
 */
public class FeeStructure implements Serializable {
    private static final long serialVersionUID = 1L;

    private String feeId;
    private String feeCategory;
    private String programme;
    private String department;
    private String academicLevel;
    private String academicYear;
    private String semester;
    private double amountRequired;
    private LocalDate paymentDeadline;

    public FeeStructure() {
    }

    public FeeStructure(
            String feeId,
            String feeCategory,
            String programme,
            String department,
            String academicLevel,
            String academicYear,
            String semester,
            double amountRequired,
            LocalDate paymentDeadline) {

        this.feeId = feeId;
        this.feeCategory = feeCategory;
        this.programme = programme;
        this.department = department;
        this.academicLevel = academicLevel;
        this.academicYear = academicYear;
        this.semester = semester;
        this.amountRequired = amountRequired;
        this.paymentDeadline = paymentDeadline;
    }

    public String getFeeId() {
        return feeId;
    }

    public void setFeeId(String feeId) {
        this.feeId = feeId;
    }

    public String getFeeCategory() {
        return feeCategory;
    }

    public void setFeeCategory(String feeCategory) {
        this.feeCategory = feeCategory;
    }

    public String getProgramme() {
        return programme;
    }

    public void setProgramme(String programme) {
        this.programme = programme;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getAcademicLevel() {
        return academicLevel;
    }

    public void setAcademicLevel(String academicLevel) {
        this.academicLevel = academicLevel;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public double getAmountRequired() {
        return amountRequired;
    }

    public void setAmountRequired(double amountRequired) {
        this.amountRequired = amountRequired;
    }

    public LocalDate getPaymentDeadline() {
        return paymentDeadline;
    }

    public void setPaymentDeadline(LocalDate paymentDeadline) {
        this.paymentDeadline = paymentDeadline;
    }

    @Override
    public String toString() {
        return "FeeStructure{" +
                "feeId='" + feeId + "', " +
                "feeCategory='" + feeCategory + "', " +
                "programme='" + programme + "', " +
                "department='" + department + "', " +
                "academicLevel='" + academicLevel + "', " +
                "academicYear='" + academicYear + "', " +
                "semester='" + semester + "', " +
                ", amountRequired=" + amountRequired +
                ", paymentDeadline=" + paymentDeadline +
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
        FeeStructure that = (FeeStructure) object;
        return Objects.equals(feeId, that.feeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(feeId);
    }
}
