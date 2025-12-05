package services;

import models.Language;
import models.Progress;
import models.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserService {

    private final List<User> users = new ArrayList<>();
    private int nextId = 1;

    public User createUser(String name) {
        User user = new User(nextId++, name);
        users.add(user);
        return user;
    }

    public Optional<User> findUserById(int id) {
        return users.stream()
                .filter(u -> u.getId() == id)
                .findFirst();
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    public void selectLanguage(User user, Language language) {
        user.setSelectedLanguage(language);
    }

    public void resetProgress(User user) {
        user.setProgress(new Progress());
    }
}
