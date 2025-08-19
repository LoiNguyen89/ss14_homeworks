package service;

import model.User;
import java.util.Optional;

public interface UserService {
    Optional<User> findByUsername(String username);
    Optional<User> findByUsernameAndPassword(String username, String password);
    void save(User user);


    default Optional<User> login(String username, String password) {
        return findByUsernameAndPassword(username, password);
    }
}
