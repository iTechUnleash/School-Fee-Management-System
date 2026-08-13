package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private String studentId;
    private String fullName;
    private String gender;
    private LocalDate dateOfBirth;
    // Retained for compatibility with existing code and serialized records.
    private String programOrClass;
    private String programme;
    private String department;
    private String level;
    private String emailAddress;
    private String telephoneNumber;
    private String guardianName;
    private String guardianContact;
    private String academicStatus;

    public Student() {
    }

    public Student(String studentId, String fullName, String gender, LocalDate dateOfBirth,
                   String programOrClass, String guardianName, String guardianContact) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.programOrClass = programOrClass;
        this.programme = programOrClass;
        this.guardianName = guardianName;
        this.guardianContact = guardianContact;
    }

    public Student(String studentId, String fullName, String gender, LocalDate dateOfBirth,
                   String programme, String department, String level, String emailAddress,
                   String telephoneNumber, String guardianName, String guardianContact,
                   String academicStatus) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        setProgramme(programme);
        this.department = department;
        this.level = level;
        this.emailAddress = emailAddress;
        this.telephoneNumber = telephoneNumber;
        this.guardianName = guardianName;
        this.guardianContact = guardianContact;
        this.academicStatus = academicStatus;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getProgramOrClass() {
        return programOrClass != null ? programOrClass : programme;
    }

    public void setProgramOrClass(String programOrClass) {
        this.programOrClass = programOrClass;
        this.programme = programOrClass;
    }

    public String getProgramme() {
        return programme != null ? programme : programOrClass;
    }

    public void setProgramme(String programme) {
        this.programme = programme;
        this.programOrClass = programme;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getTelephoneNumber() {
        return telephoneNumber;
    }

    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
    }

    public String getGuardianName() {
        return guardianName;
    }

    public void setGuardianName(String guardianName) {
        this.guardianName = guardianName;
    }

    public String getGuardianContact() {
        return guardianContact;
    }

    public void setGuardianContact(String guardianContact) {
        this.guardianContact = guardianContact;
    }

    public String getAcademicStatus() {
        return academicStatus;
    }

    public void setAcademicStatus(String academicStatus) {
        this.academicStatus = academicStatus;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", fullName='" + fullName + '\'' +
                ", gender='" + gender + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", programme='" + getProgramme() + '\'' +
                ", department='" + department + '\'' +
                ", level='" + level + '\'' +
                ", emailAddress='" + emailAddress + '\'' +
                ", telephoneNumber='" + telephoneNumber + '\'' +
                ", guardianName='" + guardianName + '\'' +
                ", guardianContact='" + guardianContact + '\'' +
                ", academicStatus='" + academicStatus + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}
