package service.Imp;

import lombok.RequiredArgsConstructor;
import model.User;
import org.springframework.stereotype.Service;
import repo.UserRepository;
import service.UserService;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public Optional<User> findByUsernameAndPassword(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password);
    }

    @Override
    public void save(User user) {
        userRepository.save(user);
    }
}
