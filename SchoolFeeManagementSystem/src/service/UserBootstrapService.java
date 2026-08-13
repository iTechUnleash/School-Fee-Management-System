package service;

import java.io.IOException;
import java.util.List;

import model.Administrator;
import model.FinanceOfficer;
import model.User;
import repository.UserRepository;
import util.PasswordUtil;

public class UserBootstrapService {
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";
    private static final String ADMIN_FULL_NAME = "System Administrator";
    private static final String ADMIN_USER_ID = "ADMIN001";

    private static final String FINANCE_USERNAME = "finance";
    private static final String FINANCE_PASSWORD = "finance123";
    private static final String FINANCE_FULL_NAME = "Finance Officer";
    private static final String FINANCE_USER_ID = "FIN001";

    private final UserRepository userRepository;

    public UserBootstrapService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void initializeDefaultAdmin() {
        List<User> users = userRepository.findAll();

        boolean hasAdministrator = false;
        boolean hasFinanceOfficer = false;

        for (User user : users) {
            if (user != null && "Administrator".equals(user.getRole())) {
                hasAdministrator = true;
            }
            if (user != null && "Finance Officer".equals(user.getRole())) {
                hasFinanceOfficer = true;
            }
        }

        if (!hasAdministrator) {
            Administrator admin = new Administrator(
                    ADMIN_USER_ID,
                    ADMIN_USERNAME,
                    PasswordUtil.hashPassword(ADMIN_PASSWORD),
                    ADMIN_FULL_NAME
            );

            try {
                userRepository.save(admin);
                System.out.println("Default administrator account created successfully.");
            } catch (IOException e) {
                System.out.println("Unable to create default administrator account.");
            } catch (IllegalArgumentException e) {
                System.out.println("Unable to create default administrator account.");
            }
        }

        if (!hasFinanceOfficer) {
            FinanceOfficer financeOfficer = new FinanceOfficer(
                    FINANCE_USER_ID,
                    FINANCE_USERNAME,
                    PasswordUtil.hashPassword(FINANCE_PASSWORD),
                    FINANCE_FULL_NAME
            );

            try {
                userRepository.save(financeOfficer);
                System.out.println("Default finance officer account created successfully.");
            } catch (IOException e) {
                System.out.println("Unable to create default finance officer account.");
            } catch (IllegalArgumentException e) {
                System.out.println("Unable to create default finance officer account.");
            }
        }
    }
}
