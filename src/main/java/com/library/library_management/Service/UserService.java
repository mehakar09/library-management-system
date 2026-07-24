package com.library.library_management.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.library_management.Repository.UserRepository;
import com.library.library_management.model.User;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User addUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public boolean canBorrow(Long userId) {
        User user = getUserById(userId);
        return user.isHasMembership();
    }

    public User grantMembership(Long userId, LocalDate expiryDate) {
        User user = getUserById(userId);
        user.setHasMembership(true);
        user.setMembershipExpiryDate(expiryDate);
        return userRepository.save(user);
    }
}