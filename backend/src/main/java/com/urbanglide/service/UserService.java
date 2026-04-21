package com.urbanglide.service;

import com.urbanglide.dto.UserRegistrationDTO;
import com.urbanglide.model.User;
import com.urbanglide.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

/**
 * UserService - Handles user-related business logic
 * 
 * SOLID: Single Responsibility - Only handles User domain operations
 * GRASP: High Cohesion - All methods relate to User management
 * Singleton Pattern: Spring manages as singleton bean
 */
@Service
public class UserService {

    private static final Logger log = Logger.getLogger(UserService.class.getName());
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User registerUser(UserRegistrationDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already registered");
        }
        User user = new User(dto.getName(), dto.getPhoneNumber(), dto.getEmail(), dto.getPassword());
        User saved = userRepository.save(user);
        log.info("User registered: " + saved.getName() + " (" + saved.getId() + ")");
        return saved;
    }

    public User loginUser(String email, String password) {
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isPresent() && user.get().getPassword().equals(password)) {
            return user.get();
        }
        throw new RuntimeException("Invalid email or password");
    }

    public User getUserById(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User updateProfile(String id, String name, String phoneNumber, String email) {
        User user = getUserById(id);
        user.updateProfile(name, phoneNumber, email);
        return userRepository.save(user);
    }
}
