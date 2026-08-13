package model;

public class Administrator extends User {
    public Administrator() {
        super();
    }

    public Administrator(String userId, String username, String passwordHash, String fullName) {
        super(userId, username, passwordHash, fullName);
    }

    @Override
    public String getRole() {
        return "Administrator";
    }

    @Override
    public String toString() {
        return "Administrator{" +
                "userId='" + getUserId() + '\'' +
                ", username='" + getUsername() + '\'' +
                ", passwordHash='" + getPasswordHash() + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", role='" + getRole() + '\'' +
                '}';
    }
}
