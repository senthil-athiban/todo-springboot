package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    public AuthService(UserRepository repo, PasswordEncoder passwordEncoder,  JwtService jwtService) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = repo;
        this.jwtService = jwtService;
    }

    public void register (String name, String email, String password) {
        String hashedPassword = passwordEncoder.encode(password);
        User user = new User(name, email, hashedPassword);
        userRepository.save(user);
    }

    public String login (String email, String password) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("No user found with the email"));
        System.out.println("db password " + user.getPassword());
        if(!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Incorrect password");
        }
        return jwtService.generateToken(user);
    }
}
