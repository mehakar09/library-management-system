package com.library.library_management.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.library.library_management.Service.UserService;
import com.library.library_management.model.User;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public User addUser(@RequestBody User user, HttpServletRequest request) {
        // Anyone can register (no auth needed for this endpoint specifically)
        return userService.addUser(user);
    }

    @GetMapping
    public List<User> getAllUsers(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null || !role.equals("ADMIN")) {
            throw new RuntimeException("Unauthorized - Admin access required");
        }
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return userService.getUserById(id);
    }

    @GetMapping("/{id}/can-borrow")
    public boolean canBorrow(@PathVariable Long id, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new RuntimeException("Unauthorized - Please login");
        }
        return userService.canBorrow(id);
    }

    @PutMapping("/{id}/grant-membership")
    public User grantMembership(@PathVariable Long id, @RequestParam String expiryDate, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (role == null || !role.equals("ADMIN")) {
            throw new RuntimeException("Unauthorized - Admin access required");
        }
        return userService.grantMembership(id, LocalDate.parse(expiryDate));
    }
}