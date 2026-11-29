package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        if (userRepository.findByUsername(user.getUsername()) != null) {
            return "Username already exists";
        }

        if (userRepository.findByEmail(user.getEmail()) != null) {
            return "Email already exists";
        }

        userRepository.save(user);
        return "User registered successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User existingUser = userRepository.findByUsername(user.getUsername());

        if (existingUser != null &&
            existingUser.getPassword().equals(user.getPassword())) {

            String token = jwtUtil.generateToken(
                    existingUser.getUsername(),
                    existingUser.getRole()
            );

            return token;
        }

        return "Invalid username or password";
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/users/{id}")
    public User getUserById(@PathVariable Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @PutMapping("/users/{id}")
    public String updateUser(@PathVariable Long id, @RequestBody User user) {

        User existingUser = userRepository.findById(id).orElse(null);

        if (existingUser == null) {
            return "User not found";
        }

        existingUser.setUsername(user.getUsername());
        existingUser.setPassword(user.getPassword());
        existingUser.setRole(user.getRole());
        existingUser.setEmail(user.getEmail());

        userRepository.save(existingUser);
        return "User updated successfully";
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {

        if (!userRepository.existsById(id)) {
            return "User not found";
        }

        userRepository.deleteById(id);
        return "User deleted successfully";
    }

    @PutMapping("/change-password/{id}")
    public String changePassword(@PathVariable Long id, @RequestBody User user) {

        User existingUser = userRepository.findById(id).orElse(null);

        if (existingUser == null) {
            return "User not found";
        }

        existingUser.setPassword(user.getPassword());
        userRepository.save(existingUser);

        return "Password changed successfully";
    }

    @PostMapping("/verify-password/{id}")
    public String verifyPassword(@PathVariable Long id, @RequestBody User user) {

        User existingUser = userRepository.findById(id).orElse(null);

        if (existingUser == null) {
            return "User not found";
        }

        if (existingUser.getPassword().equals(user.getPassword())) {
            return "Password verified successfully";
        }

        return "Incorrect password";
    }

    @GetMapping("/search/{username}")
    public User searchUser(@PathVariable String username) {
        return userRepository.findByUsername(username);
    }

    @GetMapping("/check-username/{username}")
    public String checkUsername(@PathVariable String username) {

        if (userRepository.findByUsername(username) != null) {
            return "Username already exists";
        }

        return "Username is available";
    }

    @GetMapping("/profile/{id}")
    public User getProfile(@PathVariable Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @PutMapping("/profile/{id}")
    public String updateProfile(@PathVariable Long id, @RequestBody User user) {

        User existingUser = userRepository.findById(id).orElse(null);

        if (existingUser == null) {
            return "User not found";
        }

        existingUser.setUsername(user.getUsername());
        userRepository.save(existingUser);

        return "Profile updated successfully";
    }

    @GetMapping("/users/role/{role}")
    public List<User> getUsersByRole(@PathVariable String role) {
        return userRepository.findByRole(role);
    }

    @PutMapping("/update-role/{id}")
    public String updateRole(@PathVariable Long id, @RequestBody User user) {

        User existingUser = userRepository.findById(id).orElse(null);

        if (existingUser == null) {
            return "User not found";
        }

        existingUser.setRole(user.getRole());
        userRepository.save(existingUser);

        return "Role updated successfully";
    }

    @GetMapping("/check-email/{email}")
    public String checkEmail(@PathVariable String email) {

        if (userRepository.findByEmail(email) != null) {
            return "Email already exists";
        }

        return "Email is available";
    }
}