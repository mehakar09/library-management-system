package com.library.library_management.Controller;

import com.library.library_management.model.User;
import com.library.library_management.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public User addUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @GetMapping("/{id}/can-borrow")
    public boolean canBorrow(@PathVariable Long id) {
        return userService.canBorrow(id);
    }

    @PutMapping("/{id}/grant-membership")
    public User grantMembership(@PathVariable Long id, @RequestParam String expiryDate) {
        return userService.grantMembership(id, java.time.LocalDate.parse(expiryDate));
    }

}