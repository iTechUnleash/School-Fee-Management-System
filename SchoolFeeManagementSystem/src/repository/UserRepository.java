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

import model.User;

public class UserRepository {
    private static final String DATA_DIRECTORY = "data";
    private static final String USERS_FILE = "data/users.dat";

    public User save(User user) throws IOException {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null.");
        }

        List<User> users = findAll();
        if (containsUserId(users, user.getUserId())) {
            throw new IllegalArgumentException("Duplicate user ID is not allowed.");
        }
        if (containsUsername(users, user.getUsername())) {
            throw new IllegalArgumentException("Duplicate username is not allowed.");
        }

        users.add(user);
        persistUsers(users);
        return user;
    }

    public User findByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return null;
        }

        for (User user : findAll()) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    public User findById(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            return null;
        }

        for (User user : findAll()) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }
        return null;
    }

    public List<User> findAll() {
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = in.readObject();
            if (obj instanceof List<?>) {
                List<?> loaded = (List<?>) obj;
                List<User> users = new ArrayList<>();
                for (Object item : loaded) {
                    if (item instanceof User) {
                        users.add((User) item);
                    }
                }
                return users;
            }
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }

        return new ArrayList<>();
    }

    public User update(User updatedUser) throws IOException {
        if (updatedUser == null) {
            throw new IllegalArgumentException("Updated user cannot be null.");
        }

        List<User> users = findAll();
        int index = -1;
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUserId().equals(updatedUser.getUserId())) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            throw new IllegalArgumentException("User not found for update.");
        }

        for (int i = 0; i < users.size(); i++) {
            if (i != index && users.get(i).getUsername().equals(updatedUser.getUsername())) {
                throw new IllegalArgumentException("Duplicate username is not allowed.");
            }
        }

        users.set(index, updatedUser);
        persistUsers(users);
        return updatedUser;
    }

    public boolean delete(String userId) throws IOException {
        if (userId == null || userId.trim().isEmpty()) {
            return false;
        }

        List<User> users = findAll();
        boolean removed = false;
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUserId().equals(userId)) {
                users.remove(i);
                removed = true;
                break;
            }
        }

        if (!removed) {
            return false;
        }

        persistUsers(users);
        return true;
    }

    private void persistUsers(List<User> users) throws IOException {
        File directory = new File(DATA_DIRECTORY);
        if (!directory.exists()) {
            boolean created = directory.mkdirs();
            if (!created) {
                throw new IOException("Could not create data directory.");
            }
        }

        File file = new File(USERS_FILE);
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(new ArrayList<>(users));
        }
    }

    private boolean containsUserId(List<User> users, String userId) {
        if (userId == null) {
            return false;
        }

        for (User user : users) {
            if (user != null && userId.equals(user.getUserId())) {
                return true;
            }
        }
        return false;
    }

    private boolean containsUsername(List<User> users, String username) {
        if (username == null) {
            return false;
        }

        for (User user : users) {
            if (user != null && username.equals(user.getUsername())) {
                return true;
            }
        }
        return false;
    }
}
