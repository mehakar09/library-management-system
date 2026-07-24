package com.library.library_management.Controller;

import com.library.library_management.Service.JwtService;
import com.library.library_management.Service.UserService;
import com.library.library_management.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody RegisterRequest request) {

        Map<String, Object> response = new HashMap<>();

        try {
            User user = new User();

            user.setName(request.getName());
            user.setEmail(request.getEmail());
            user.setUsername(request.getUsername());
            user.setPassword(passwordEncoder.encode(request.getPassword()));

            User savedUser = userService.addUser(user);

            String token = jwtService.generateToken(
                    savedUser.getId(),
                    savedUser.getUsername(),
                    "MEMBER"
            );

            response.put("success", true);
            response.put("token", token);
            response.put("userId", savedUser.getId());
            response.put("role", "MEMBER");

        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }

        return response;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest request) {

        Map<String, Object> response = new HashMap<>();

        try {

            User user = userService.getUserByUsername(request.getUsername());

            if (user != null &&
                    passwordEncoder.matches(request.getPassword(), user.getPassword())) {

                String token = jwtService.generateToken(
                        user.getId(),
                        user.getUsername(),
                        user.getRole().toString()
                );

                response.put("success", true);
                response.put("token", token);
                response.put("userId", user.getId());
                response.put("role", user.getRole().toString());

            } else {

                response.put("success", false);
                response.put("error", "Invalid credentials");
            }

        } catch (Exception e) {

            response.put("success", false);
            response.put("error", "User not found");
        }

        return response;
    }
}

class LoginRequest {

    private String username;
    private String password;

    public LoginRequest() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

class RegisterRequest {

    private String name;
    private String email;
    private String username;
    private String password;

    public RegisterRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}