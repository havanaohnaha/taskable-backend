package com.taskable.taskable.controller;

import com.taskable.taskable.entity.User;
import com.taskable.taskable.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ✅ REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user) {

        // simple check
        userRepository.findByEmail(user.getEmail())
                .ifPresent(u -> {
                    throw new RuntimeException("Email already exists");
                });

        return userRepository.save(user);
    }

    // ✅ LOGIN (simple version, hackathon-safe)
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User loginRequest) {

        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(loginRequest.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        // response for frontend
        Map<String, Object> response = new HashMap<>();
        response.put("id", user.getId());
        response.put("role", user.getRole());
        response.put("email", user.getEmail());

        return response;
    }
}
