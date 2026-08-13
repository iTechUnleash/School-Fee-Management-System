package model;

public class FinanceOfficer extends User {
    public FinanceOfficer() {
        super();
    }

    public FinanceOfficer(String userId, String username, String passwordHash, String fullName) {
        super(userId, username, passwordHash, fullName);
    }

    @Override
    public String getRole() {
        return "Finance Officer";
    }

    @Override
    public String toString() {
        return "FinanceOfficer{" +
                "userId='" + getUserId() + '\'' +
                ", username='" + getUsername() + '\'' +
                ", passwordHash='" + getPasswordHash() + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", role='" + getRole() + '\'' +
                '}';
    }
}
