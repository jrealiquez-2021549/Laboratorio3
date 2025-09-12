
package com.juliorealiquez.kinalproyect.service;
import com.juliorealiquez.kinalproyect.model.User;
import com.juliorealiquez.kinalproyect.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public User saveUser(User user) {
        validateUniqueFields(user, null);
        return userRepository.save(user);
    }

    @Override
    public User updateUser(Integer id, User user) {
        User existingUser = userRepository.findById(id).orElse(null);
        if (existingUser != null) {
            validateUniqueFields(user, id);
            existingUser.setFirstName(user.getFirstName());
            existingUser.setLastName(user.getLastName());
            existingUser.setEmail(user.getEmail());
            return userRepository.save(existingUser);
        }
        return null;
    }

    @Override
    public boolean deleteUser(Integer id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private void validateUniqueFields(User user, Integer id) {
        userRepository.findByFirstName(user.getFirstName())
                .filter(u -> !u.getId().equals(id))
                .ifPresent(u -> { throw new DuplicateFieldException("El nombre ya está en uso"); });

        userRepository.findByLastName(user.getLastName())
                .filter(u -> !u.getId().equals(id))
                .ifPresent(u -> { throw new DuplicateFieldException("El apellido ya está en uso"); });

        userRepository.findByEmail(user.getEmail())
                .filter(u -> !u.getId().equals(id))
                .ifPresent(u -> { throw new DuplicateFieldException("El email ya está en uso"); });
    }
}