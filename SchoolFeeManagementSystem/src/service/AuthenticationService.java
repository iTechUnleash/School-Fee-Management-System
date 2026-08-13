package service;

import interfaces.Authenticatable;
import model.User;
import repository.UserRepository;
import util.PasswordUtil;
import exception.InvalidLoginException;

public class AuthenticationService implements Authenticatable {
    private final UserRepository userRepository;

    public AuthenticationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public boolean login(String username, String password) {
        try {
            authenticate(username, password);
            return true;
        } catch (InvalidLoginException e) {
            return false;
        }
    }

    public User authenticate(String username, String password) throws InvalidLoginException {
        if (username == null || username.trim().isEmpty()) {
            throw new InvalidLoginException("Username or password is invalid.");
        }

        if (password == null || password.isEmpty()) {
            throw new InvalidLoginException("Username or password is invalid.");
        }

        User user = userRepository.findByUsername(username.trim());
        if (user == null) {
            throw new InvalidLoginException("Username or password is invalid.");
        }

        if (!PasswordUtil.verifyPassword(password, user.getPasswordHash())) {
            throw new InvalidLoginException("Username or password is invalid.");
        }

        return user;
    }
}
