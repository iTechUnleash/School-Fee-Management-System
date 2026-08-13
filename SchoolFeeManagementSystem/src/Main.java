import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import exception.InvalidLoginException;
import exception.FeeStructureValidationException;
import exception.StudentValidationException;
import model.FeeStructure;
import model.Student;
import model.User;
import repository.FeeStructureRepository;
import repository.StudentRepository;
import repository.UserRepository;
import service.AuthenticationService;
import service.FeeStructureService;
import service.StudentService;
import service.UserBootstrapService;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        UserRepository userRepository = new UserRepository();
        UserBootstrapService bootstrapService =
                new UserBootstrapService(userRepository);

        StudentRepository studentRepository = new StudentRepository();
        StudentService studentService =
                new StudentService(studentRepository);

        FeeStructureRepository feeStructureRepository =
                new FeeStructureRepository();
        FeeStructureService feeStructureService =
                new FeeStructureService(feeStructureRepository);

        bootstrapService.initializeDefaultAdmin();

        System.out.println("========================================");
        System.out.println("      SCHOOL FEE MANAGEMENT SYSTEM");
        System.out.println("========================================");

        System.out.print("Username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        AuthenticationService authenticationService =
                new AuthenticationService(userRepository);

        try {

            User authenticatedUser =
                    authenticationService.authenticate(username, password);

            System.out.println("========================================");
            System.out.println("         LOGIN SUCCESSFUL");
            System.out.println("========================================");
            System.out.println("Welcome, " + authenticatedUser.getFullName());
            System.out.println("Role: " + authenticatedUser.getRole());

            if ("Administrator".equalsIgnoreCase(authenticatedUser.getRole())) {

                administratorMenu(
                        scanner,
                        authenticatedUser,
                        feeStructureService
                );

            } else if ("Finance Officer".equalsIgnoreCase(authenticatedUser.getRole())) {

                financeOfficerMenu(
                        scanner,
                        authenticatedUser,
                        studentService
                );

            } else {

                System.out.println("Unknown user role.");
            }

        } catch (InvalidLoginException e) {

            System.out.println("========================================");
            System.out.println("          LOGIN FAILED");
            System.out.println("========================================");
            System.out.println("Invalid username or password.");

        } finally {

            scanner.close();
        }
    }

    // ============================================================
    // ADMINISTRATOR MENU
    // ============================================================

    private static void administratorMenu(
            Scanner scanner,
            User authenticatedUser,
            FeeStructureService feeStructureService) {

        boolean running = true;

        while (running) {

            System.out.println("========================================");
            System.out.println("       ADMINISTRATOR DASHBOARD");
            System.out.println("========================================");
            System.out.println("Welcome, " + authenticatedUser.getFullName());
            System.out.println("1. Manage Users");
            System.out.println("2. Manage Fee Structures");
            System.out.println("3. Manage Scholarships");
            System.out.println("4. View Financial Reports");
            System.out.println("5. System Settings");
            System.out.println("6. Logout");
            System.out.print("Select an option: ");

            String input = scanner.nextLine().trim();

            try {

                int option = Integer.parseInt(input);

                switch (option) {

                    case 1:
                        System.out.println("Feature coming soon.");
                        break;

                    case 2:
                        manageFeeStructures(scanner, feeStructureService);
                        break;

                    case 3:
                    case 4:
                    case 5:
                        System.out.println("Feature coming soon.");
                        break;

                    case 6:
                        System.out.println("Logged out successfully.");
                        running = false;
                        break;

                    default:
                        System.out.println(
                                "Invalid option. Please select a number from 1 to 6."
                        );
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Please enter a number."
                );
            }
        }
    }

    // ============================================================
    // FINANCE OFFICER MENU
    // ============================================================

    private static void financeOfficerMenu(
            Scanner scanner,
            User authenticatedUser,
            StudentService studentService) {

        boolean running = true;

        while (running) {

            System.out.println("========================================");
            System.out.println("        FINANCE OFFICER DASHBOARD");
            System.out.println("========================================");
            System.out.println("Welcome, " + authenticatedUser.getFullName());
            System.out.println("1. Register Student");
            System.out.println("2. Search Student");
            System.out.println("3. List All Students");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Assign Fees");
            System.out.println("7. Record Payment");
            System.out.println("8. Generate Receipt");
            System.out.println("9. View Student Balance");
            System.out.println("10. Logout");
            System.out.print("Select an option: ");

            String input = scanner.nextLine().trim();

            try {

                int option = Integer.parseInt(input);

                switch (option) {

                    case 1:
                        registerStudent(scanner, studentService);
                        break;

                    case 2:
                        searchStudent(scanner, studentService);
                        break;

                    case 3:
                        listAllStudents(studentService);
                        break;

                    case 4:
                        updateStudent(scanner, studentService);
                        break;

                    case 5:
                        deleteStudent(scanner, studentService);
                        break;

                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        System.out.println("Feature coming soon.");
                        break;

                    case 10:
                        System.out.println("Logged out successfully.");
                        running = false;
                        break;

                    default:
                        System.out.println(
                                "Invalid option. Please select a number from 1 to 10."
                        );
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Please enter a number."
                );
            }
        }
    }

    // ============================================================
    // REGISTER STUDENT
    // ============================================================

    private static void registerStudent(
            Scanner scanner,
            StudentService studentService) {

        System.out.println("========================================");
        System.out.println("          REGISTER STUDENT");
        System.out.println("========================================");

        try {

            System.out.print("Student ID: ");
            String studentId = scanner.nextLine().trim();

            System.out.print("Full Name: ");
            String fullName = scanner.nextLine().trim();

            System.out.print("Gender: ");
            String gender = scanner.nextLine().trim();

            System.out.print("Date of Birth (YYYY-MM-DD): ");
            String dateOfBirthInput = scanner.nextLine().trim();

            LocalDate dateOfBirth;

            try {

                dateOfBirth = LocalDate.parse(dateOfBirthInput);

            } catch (DateTimeParseException e) {

                System.out.println("========================================");
                System.out.println("          REGISTRATION FAILED");
                System.out.println("========================================");
                System.out.println(
                        "Invalid date format. Please use YYYY-MM-DD."
                );
                return;
            }

            System.out.print("Programme: ");
            String programme = scanner.nextLine().trim();

            System.out.print("Department: ");
            String department = scanner.nextLine().trim();

            System.out.print("Level: ");
            String level = scanner.nextLine().trim();

            System.out.print("Email Address: ");
            String emailAddress = scanner.nextLine().trim();

            System.out.print("Telephone Number: ");
            String telephoneNumber = scanner.nextLine().trim();

            System.out.print("Guardian Name: ");
            String guardianName = scanner.nextLine().trim();

            System.out.print("Guardian Contact: ");
            String guardianContact = scanner.nextLine().trim();

            System.out.print("Academic Status: ");
            String academicStatus = scanner.nextLine().trim();

            Student student = new Student(
                    studentId,
                    fullName,
                    gender,
                    dateOfBirth,
                    programme,
                    department,
                    level,
                    emailAddress,
                    telephoneNumber,
                    guardianName,
                    guardianContact,
                    academicStatus
            );

            studentService.registerStudent(student);

            System.out.println("========================================");
            System.out.println("       REGISTRATION SUCCESSFUL");
            System.out.println("========================================");
            System.out.println("Student registered successfully.");
            System.out.println();
            System.out.println("Student ID: " + student.getStudentId());
            System.out.println("Name: " + student.getFullName());

        } catch (StudentValidationException e) {

            System.out.println("========================================");
            System.out.println("          REGISTRATION FAILED");
            System.out.println("========================================");
            System.out.println(e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println("========================================");
            System.out.println("          REGISTRATION FAILED");
            System.out.println("========================================");
            System.out.println(e.getMessage());
        }
    }

    // ============================================================
    // SEARCH STUDENT
    // ============================================================

    private static void searchStudent(
            Scanner scanner,
            StudentService studentService) {

        boolean searching = true;

        while (searching) {

            System.out.println("========================================");
            System.out.println("          SEARCH STUDENT");
            System.out.println("========================================");
            System.out.println("1. Search by Student ID");
            System.out.println("2. Search by Student Name");
            System.out.println("3. Search Any Student Field");
            System.out.println("4. Back");
            System.out.print("Select an option: ");

            String input = scanner.nextLine().trim();

            try {

                int option = Integer.parseInt(input);

                switch (option) {

                    case 1:
                        searchStudentById(scanner, studentService);
                        break;

                    case 2:
                        searchStudentByName(scanner, studentService);
                        break;

                    case 3:
                        searchStudentsByField(scanner, studentService);
                        break;

                    case 4:
                        searching = false;
                        break;

                    default:
                        System.out.println(
                                "Invalid option. Please select a number from 1 to 4."
                        );
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Please enter a number."
                );
            }
        }
    }

    // ============================================================
    // SEARCH BY STUDENT ID
    // ============================================================

    private static void searchStudentById(
            Scanner scanner,
            StudentService studentService) {

        System.out.print("Student ID: ");

        String studentId = scanner.nextLine().trim();

        if (studentId.isEmpty()) {

            System.out.println("Search value cannot be empty.");
            return;
        }

        Optional<Student> result =
                studentService.findStudentById(studentId);

        System.out.println("========================================");

        if (result.isPresent()) {

            System.out.println("          STUDENT FOUND");
            System.out.println("========================================");

            displayStudent(result.get());

        } else {

            System.out.println("Student not found.");
        }
    }

    // ============================================================
    // SEARCH BY STUDENT NAME
    // ============================================================

    private static void searchStudentByName(
            Scanner scanner,
            StudentService studentService) {

        System.out.print("Enter student name: ");

        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {

            System.out.println("Search value cannot be empty.");
            return;
        }

        List<Student> students =
                studentService.searchStudentsByName(name);

        System.out.println("========================================");

        if (students.isEmpty()) {

            System.out.println(
                    "No students found matching \"" + name + "\"."
            );

            return;
        }

        System.out.println("       SEARCH RESULTS");
        System.out.println("========================================");

        for (int i = 0; i < students.size(); i++) {

            Student student = students.get(i);

            System.out.println(
                    (i + 1) + ". "
                            + student.getStudentId()
                            + " - "
                            + student.getFullName()
            );
        }

        System.out.println();
    }

    // ============================================================
    // LIST ALL STUDENTS
    // ============================================================

    private static void searchStudentsByField(
            Scanner scanner,
            StudentService studentService) {

        System.out.print("Search value (programme, department, level, email, phone, status, etc.): ");
        String searchTerm = scanner.nextLine().trim();

        if (searchTerm.isEmpty()) {
            System.out.println("Search value cannot be empty.");
            return;
        }

        List<Student> students = studentService.searchStudents(searchTerm);
        System.out.println("========================================");
        System.out.println("       SEARCH RESULTS");
        System.out.println("========================================");

        if (students.isEmpty()) {
            System.out.println("No students found matching \"" + searchTerm + "\".");
            return;
        }

        for (Student student : students) {
            displayStudent(student);
        }
    }

    private static void listAllStudents(
            StudentService studentService) {

        System.out.println("========================================");
        System.out.println("          ALL STUDENTS");
        System.out.println("========================================");

        List<Student> students =
                studentService.getAllStudents();

        if (students.isEmpty()) {

            System.out.println("No students registered yet.");
            return;
        }

        for (int i = 0; i < students.size(); i++) {

            System.out.println();
            System.out.println((i + 1) + ". ");

            displayStudent(students.get(i));
        }

        System.out.println();
    }

    // ============================================================
    // UPDATE STUDENT
    // ============================================================

    private static void updateStudent(
            Scanner scanner,
            StudentService studentService) {

        System.out.println("========================================");
        System.out.println("          UPDATE STUDENT");
        System.out.println("========================================");

        System.out.print("Enter Student ID to update: ");

        String studentId = scanner.nextLine().trim();

        if (studentId.isEmpty()) {

            System.out.println("Student ID cannot be empty.");
            return;
        }

        Optional<Student> result =
                studentService.findStudentById(studentId);

        if (result.isEmpty()) {

            System.out.println("Student not found.");
            return;
        }

        Student existingStudent = result.get();

        System.out.println();
        System.out.println("Current student information:");
        System.out.println("----------------------------------------");

        displayStudent(existingStudent);

        System.out.println();
        System.out.println("Enter the new student information.");
        System.out.println(
                "The Student ID will remain unchanged."
        );

        try {

            System.out.print(
                    "Full Name [" + existingStudent.getFullName() + "]: "
            );

            String fullName = scanner.nextLine().trim();

            if (fullName.isEmpty()) {
                fullName = existingStudent.getFullName();
            }

            System.out.print(
                    "Gender [" + existingStudent.getGender() + "]: "
            );

            String gender = scanner.nextLine().trim();

            if (gender.isEmpty()) {
                gender = existingStudent.getGender();
            }

            System.out.print(
                    "Date of Birth ["
                            + existingStudent.getDateOfBirth()
                            + "] (YYYY-MM-DD): "
            );

            String dateInput = scanner.nextLine().trim();

            LocalDate dateOfBirth;

            if (dateInput.isEmpty()) {

                dateOfBirth = existingStudent.getDateOfBirth();

            } else {

                try {

                    dateOfBirth = LocalDate.parse(dateInput);

                } catch (DateTimeParseException e) {

                    System.out.println(
                            "Invalid date format. Please use YYYY-MM-DD."
                    );
                    return;
                }
            }

            String programme = readStudentText(
                    scanner, "Programme", existingStudent.getProgramme());
            String department = readStudentText(
                    scanner, "Department", existingStudent.getDepartment());
            String level = readStudentText(
                    scanner, "Level", existingStudent.getLevel());
            String emailAddress = readStudentText(
                    scanner, "Email Address", existingStudent.getEmailAddress());
            String telephoneNumber = readStudentText(
                    scanner, "Telephone Number", existingStudent.getTelephoneNumber());

            System.out.print(
                    "Guardian Name ["
                            + existingStudent.getGuardianName()
                            + "]: "
            );

            String guardianName = scanner.nextLine().trim();

            if (guardianName.isEmpty()) {
                guardianName = existingStudent.getGuardianName();
            }

            System.out.print(
                    "Guardian Contact ["
                            + existingStudent.getGuardianContact()
                            + "]: "
            );

            String guardianContact = scanner.nextLine().trim();

            if (guardianContact.isEmpty()) {
                guardianContact = existingStudent.getGuardianContact();
            }

            String academicStatus = readStudentText(
                    scanner, "Academic Status", existingStudent.getAcademicStatus());

            Student updatedStudent = new Student(
                    studentId,
                    fullName,
                    gender,
                    dateOfBirth,
                    programme,
                    department,
                    level,
                    emailAddress,
                    telephoneNumber,
                    guardianName,
                    guardianContact,
                    academicStatus
            );

            studentService.updateStudent(updatedStudent);

            System.out.println("========================================");
            System.out.println("         UPDATE SUCCESSFUL");
            System.out.println("========================================");
            System.out.println(
                    "Student " + studentId
                            + " has been updated successfully."
            );

        } catch (StudentValidationException e) {

            System.out.println("========================================");
            System.out.println("          UPDATE FAILED");
            System.out.println("========================================");
            System.out.println(e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println("========================================");
            System.out.println("          UPDATE FAILED");
            System.out.println("========================================");
            System.out.println(e.getMessage());
        }
    }

    // ============================================================
    // DELETE STUDENT
    // ============================================================

    private static String readStudentText(
            Scanner scanner, String label, String currentValue) {

        String displayedValue = currentValue == null ? "Not recorded" : currentValue;
        System.out.print(label + " [" + displayedValue + "]: ");
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? currentValue : value;
    }

    private static void deleteStudent(
            Scanner scanner,
            StudentService studentService) {

        System.out.println("========================================");
        System.out.println("          DELETE STUDENT");
        System.out.println("========================================");

        System.out.print("Enter Student ID to delete: ");

        String studentId = scanner.nextLine().trim();

        if (studentId.isEmpty()) {

            System.out.println("Student ID cannot be empty.");
            return;
        }

        Optional<Student> result =
                studentService.findStudentById(studentId);

        if (result.isEmpty()) {

            System.out.println("Student not found.");
            return;
        }

        Student student = result.get();

        System.out.println();
        System.out.println("Student to be deleted:");
        System.out.println("----------------------------------------");

        displayStudent(student);

        System.out.print(
                "Are you sure you want to delete this student? (yes/no): "
        );

        String confirmation =
                scanner.nextLine().trim();

        if (!confirmation.equalsIgnoreCase("yes")) {

            System.out.println(
                    "Delete operation cancelled."
            );
            return;
        }

        try {

    studentService.deleteStudent(studentId);

    System.out.println("========================================");
    System.out.println("         DELETE SUCCESSFUL");
    System.out.println("========================================");
    System.out.println(
            "Student " + studentId
                    + " has been deleted successfully."
    );

} catch (StudentValidationException e) {

    System.out.println("========================================");
    System.out.println("          DELETE FAILED");
    System.out.println("========================================");
    System.out.println(e.getMessage());

} catch (IllegalArgumentException e) {

    System.out.println("========================================");
    System.out.println("          DELETE FAILED");
    System.out.println("========================================");
    System.out.println(e.getMessage());
}
}


    // ============================================================
    // DISPLAY STUDENT
    // ============================================================

    private static void displayStudent(Student student) {

        System.out.println(
                "Student ID: " + student.getStudentId()
        );

        System.out.println(
                "Full Name: " + student.getFullName()
        );

        System.out.println(
                "Gender: " + student.getGender()
        );

        System.out.println(
                "Date of Birth: " + student.getDateOfBirth()
        );

        System.out.println(
                "Programme: " + student.getProgramme()
        );

        System.out.println(
                "Department: " + student.getDepartment()
        );

        System.out.println(
                "Level: " + student.getLevel()
        );

        System.out.println(
                "Email Address: " + student.getEmailAddress()
        );

        System.out.println(
                "Telephone Number: " + student.getTelephoneNumber()
        );

        System.out.println(
                "Guardian Name: " + student.getGuardianName()
        );

        System.out.println(
                "Guardian Contact: " + student.getGuardianContact()
        );

        System.out.println(
                "Academic Status: " + student.getAcademicStatus()
        );

        System.out.println("----------------------------------------");
    }

    // ============================================================
    // FEE STRUCTURE MANAGEMENT
    // ============================================================

    private static void manageFeeStructures(
            Scanner scanner,
            FeeStructureService feeStructureService) {

        boolean managing = true;

        while (managing) {

            System.out.println("========================================");
            System.out.println("      FEE STRUCTURE MANAGEMENT");
            System.out.println("========================================");
            System.out.println("1. Create Fee Structure");
            System.out.println("2. View All Fee Structures");
            System.out.println("3. Search Fee Structure");
            System.out.println("4. Update Fee Structure");
            System.out.println("5. Delete Fee Structure");
            System.out.println("6. Back");
            System.out.print("Select an option: ");

            switch (scanner.nextLine().trim()) {
                case "1":
                    createFeeStructure(scanner, feeStructureService);
                    break;
                case "2":
                    viewAllFeeStructures(feeStructureService);
                    break;
                case "3":
                    searchFeeStructures(scanner, feeStructureService);
                    break;
                case "4":
                    updateFeeStructure(scanner, feeStructureService);
                    break;
                case "5":
                    deleteFeeStructure(scanner, feeStructureService);
                    break;
                case "6":
                    managing = false;
                    break;
                default:
                    System.out.println("Invalid option. Please select a number from 1 to 6.");
            }
        }
    }

    private static void createFeeStructure(
            Scanner scanner,
            FeeStructureService feeStructureService) {

        System.out.println("========================================");
        System.out.println("       CREATE FEE STRUCTURE");
        System.out.println("========================================");

        FeeStructure feeStructure = readFeeStructure(scanner, null);

        if (feeStructure == null) {
            return;
        }

        try {
            feeStructureService.createFeeStructure(feeStructure);
            System.out.println("========================================");
            System.out.println("      CREATION SUCCESSFUL");
            System.out.println("========================================");
            System.out.println("Fee structure " + feeStructure.getFeeId()
                    + " created successfully.");
        } catch (FeeStructureValidationException | IllegalArgumentException e) {
            printFeeStructureFailure("CREATION FAILED", e.getMessage());
        }
    }

    private static void viewAllFeeStructures(
            FeeStructureService feeStructureService) {

        System.out.println("========================================");
        System.out.println("      ALL FEE STRUCTURES");
        System.out.println("========================================");
        displayFeeStructures(feeStructureService.getAllFeeStructures());
    }

    private static void searchFeeStructures(
            Scanner scanner,
            FeeStructureService feeStructureService) {

        boolean searching = true;

        while (searching) {
            System.out.println("========================================");
            System.out.println("       SEARCH FEE STRUCTURE");
            System.out.println("========================================");
            System.out.println("1. Search by Fee ID");
            System.out.println("2. Search by Category");
            System.out.println("3. Search by Programme");
            System.out.println("4. Search by Academic Year");
            System.out.println("5. Back");
            System.out.print("Select an option: ");

            String option = scanner.nextLine().trim();
            List<FeeStructure> feeStructures = null;

            switch (option) {
                case "1":
                    System.out.print("Fee ID: ");
                    String feeId = scanner.nextLine().trim();
                    if (feeId.isEmpty()) {
                        System.out.println("Search value cannot be empty.");
                        break;
                    }
                    Optional<FeeStructure> result =
                            feeStructureService.findFeeStructureById(feeId);
                    if (result.isPresent()) {
                        System.out.println("========================================");
                        System.out.println("       FEE STRUCTURE FOUND");
                        System.out.println("========================================");
                        displayFeeStructure(result.get());
                    } else {
                        System.out.println("Fee structure not found.");
                    }
                    break;
                case "2":
                    feeStructures = searchFeeStructuresByText(
                            scanner, feeStructureService, "Fee Category", 2);
                    break;
                case "3":
                    feeStructures = searchFeeStructuresByText(
                            scanner, feeStructureService, "Programme", 3);
                    break;
                case "4":
                    feeStructures = searchFeeStructuresByText(
                            scanner, feeStructureService, "Academic Year", 4);
                    break;
                case "5":
                    searching = false;
                    break;
                default:
                    System.out.println("Invalid option. Please select a number from 1 to 5.");
            }

            if (feeStructures != null) {
                System.out.println("========================================");
                System.out.println("       SEARCH RESULTS");
                System.out.println("========================================");
                displayFeeStructures(feeStructures);
            }
        }
    }

    private static List<FeeStructure> searchFeeStructuresByText(
            Scanner scanner,
            FeeStructureService feeStructureService,
            String label,
            int searchType) {

        System.out.print(label + ": ");
        String searchValue = scanner.nextLine().trim();

        if (searchValue.isEmpty()) {
            System.out.println("Search value cannot be empty.");
            return null;
        }

        if (searchType == 2) {
            return feeStructureService.searchByCategory(searchValue);
        }
        if (searchType == 3) {
            return feeStructureService.searchByProgramme(searchValue);
        }
        return feeStructureService.searchByAcademicYear(searchValue);
    }

    private static void updateFeeStructure(
            Scanner scanner,
            FeeStructureService feeStructureService) {

        System.out.println("========================================");
        System.out.println("       UPDATE FEE STRUCTURE");
        System.out.println("========================================");
        System.out.print("Enter Fee ID to update: ");
        String feeId = scanner.nextLine().trim();

        Optional<FeeStructure> result =
                feeStructureService.findFeeStructureById(feeId);

        if (result.isEmpty()) {
            System.out.println("Fee structure not found.");
            return;
        }

        System.out.println("Current fee structure information:");
        System.out.println("----------------------------------------");
        displayFeeStructure(result.get());
        System.out.println("Enter new values, or press Enter to keep the current value.");

        FeeStructure updatedFeeStructure = readFeeStructure(scanner, result.get());

        if (updatedFeeStructure == null) {
            return;
        }

        try {
            feeStructureService.updateFeeStructure(updatedFeeStructure);
            System.out.println("========================================");
            System.out.println("       UPDATE SUCCESSFUL");
            System.out.println("========================================");
            System.out.println("Fee structure " + feeId + " updated successfully.");
        } catch (FeeStructureValidationException | IllegalArgumentException e) {
            printFeeStructureFailure("UPDATE FAILED", e.getMessage());
        }
    }

    private static void deleteFeeStructure(
            Scanner scanner,
            FeeStructureService feeStructureService) {

        System.out.println("========================================");
        System.out.println("       DELETE FEE STRUCTURE");
        System.out.println("========================================");
        System.out.print("Enter Fee ID to delete: ");
        String feeId = scanner.nextLine().trim();

        Optional<FeeStructure> result =
                feeStructureService.findFeeStructureById(feeId);

        if (result.isEmpty()) {
            System.out.println("Fee structure not found.");
            return;
        }

        System.out.println("Fee structure to be deleted:");
        System.out.println("----------------------------------------");
        displayFeeStructure(result.get());
        System.out.print("Are you sure you want to delete this fee structure? (yes/no): ");

        if (!scanner.nextLine().trim().equalsIgnoreCase("yes")) {
            System.out.println("Delete operation cancelled.");
            return;
        }

        try {
            feeStructureService.deleteFeeStructure(feeId);
            System.out.println("========================================");
            System.out.println("       DELETE SUCCESSFUL");
            System.out.println("========================================");
            System.out.println("Fee structure " + feeId + " deleted successfully.");
        } catch (FeeStructureValidationException | IllegalArgumentException e) {
            printFeeStructureFailure("DELETE FAILED", e.getMessage());
        }
    }

    private static FeeStructure readFeeStructure(
            Scanner scanner,
            FeeStructure existingFeeStructure) {

        String feeId = readFeeText(scanner, "Fee ID", existingFeeStructure == null
                ? null : existingFeeStructure.getFeeId(), existingFeeStructure != null);
        String feeCategory = readFeeText(scanner, "Fee Category", existingFeeStructure == null
                ? null : existingFeeStructure.getFeeCategory(), false);
        String programme = readFeeText(scanner, "Programme", existingFeeStructure == null
                ? null : existingFeeStructure.getProgramme(), false);
        String department = readFeeText(scanner, "Department", existingFeeStructure == null
                ? null : existingFeeStructure.getDepartment(), false);
        String academicLevel = readFeeText(scanner, "Academic Level", existingFeeStructure == null
                ? null : existingFeeStructure.getAcademicLevel(), false);
        String academicYear = readFeeText(scanner, "Academic Year", existingFeeStructure == null
                ? null : existingFeeStructure.getAcademicYear(), false);
        String semester = readFeeText(scanner, "Semester", existingFeeStructure == null
                ? null : existingFeeStructure.getSemester(), false);

        double amountRequired = readFeeAmount(scanner, existingFeeStructure);
        if (Double.isNaN(amountRequired)) {
            return null;
        }

        LocalDate paymentDeadline = readFeeDeadline(scanner, existingFeeStructure);
        if (paymentDeadline == null) {
            return null;
        }

        return new FeeStructure(feeId, feeCategory, programme, department,
                academicLevel, academicYear, semester, amountRequired, paymentDeadline);
    }

    private static String readFeeText(
            Scanner scanner, String label, String currentValue, boolean readOnly) {

        if (readOnly) {
            System.out.println(label + ": " + currentValue);
            return currentValue;
        }

        String prompt = currentValue == null ? label + ": "
                : label + " [" + currentValue + "]: ";
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() && currentValue != null ? currentValue : value;
    }

    private static double readFeeAmount(
            Scanner scanner, FeeStructure existingFeeStructure) {

        String prompt = existingFeeStructure == null ? "Amount Required: "
                : "Amount Required [" + existingFeeStructure.getAmountRequired() + "]: ";
        System.out.print(prompt);
        String input = scanner.nextLine().trim();

        if (input.isEmpty() && existingFeeStructure != null) {
            return existingFeeStructure.getAmountRequired();
        }

        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
            return Double.NaN;
        }
    }

    private static LocalDate readFeeDeadline(
            Scanner scanner, FeeStructure existingFeeStructure) {

        String prompt = existingFeeStructure == null
                ? "Payment Deadline (YYYY-MM-DD): "
                : "Payment Deadline [" + existingFeeStructure.getPaymentDeadline()
                        + "] (YYYY-MM-DD): ";
        System.out.print(prompt);
        String input = scanner.nextLine().trim();

        if (input.isEmpty() && existingFeeStructure != null) {
            return existingFeeStructure.getPaymentDeadline();
        }

        try {
            return LocalDate.parse(input);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            return null;
        }
    }

    private static void displayFeeStructures(List<FeeStructure> feeStructures) {

        if (feeStructures.isEmpty()) {
            System.out.println("No fee structures found.");
            return;
        }

        for (int i = 0; i < feeStructures.size(); i++) {
            System.out.println();
            System.out.println((i + 1) + ".");
            displayFeeStructure(feeStructures.get(i));
        }
    }

    private static void displayFeeStructure(FeeStructure feeStructure) {

        System.out.println("Fee ID: " + feeStructure.getFeeId());
        System.out.println("Fee Category: " + feeStructure.getFeeCategory());
        System.out.println("Programme: " + feeStructure.getProgramme());
        System.out.println("Department: " + feeStructure.getDepartment());
        System.out.println("Academic Level: " + feeStructure.getAcademicLevel());
        System.out.println("Academic Year: " + feeStructure.getAcademicYear());
        System.out.println("Semester: " + feeStructure.getSemester());
        System.out.println("Amount Required: " + feeStructure.getAmountRequired());
        System.out.println("Payment Deadline: " + feeStructure.getPaymentDeadline());
        System.out.println("----------------------------------------");
    }

    private static void printFeeStructureFailure(String title, String message) {

        System.out.println("========================================");
        System.out.println("       " + title);
        System.out.println("========================================");
        System.out.println(message);
    }
}
