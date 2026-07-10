package com.yaman.FocusLog.service;

import com.yaman.FocusLog.dto.LoginRequest;
import com.yaman.FocusLog.dto.RegisterRequest;
import com.yaman.FocusLog.dto.AuthResponse;
import com.yaman.FocusLog.model.User;
import com.yaman.FocusLog.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public AuthResponse register(RegisterRequest request) {
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Bitte Name ausfüllen");
        }
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Bitte E-Mail ausfüllen");
        }
        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            throw new IllegalArgumentException("Bitte Passwort ausfüllen");
        }

        if (userRepository.existsByEmail(request.getEmail().trim())) {
            throw new IllegalArgumentException("E-Mail wird bereits verwendet");
        }

        User user = new User();
        user.setName(request.getName().trim());
        user.setEmail(request.getEmail().trim().toLowerCase());
        
        // Hash password with BCrypt
        String passwordHash = BCrypt.hashpw(request.getPassword(), BCrypt.gensalt());
        user.setPasswordHash(passwordHash);

        User savedUser = userRepository.save(user);

        return new AuthResponse(
            "Benutzer erfolgreich registriert",
            savedUser.getId(),
            savedUser.getName(),
            savedUser.getEmail()
        );
    }

    public AuthResponse login(LoginRequest request) {
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Bitte E-Mail ausfüllen");
        }
        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            throw new IllegalArgumentException("Bitte Passwort ausfüllen");
        }

        User user = userRepository.findByEmail(request.getEmail().trim().toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("Benutzer nicht gefunden"));

        if (!BCrypt.checkpw(request.getPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Passwort ist falsch");
        }

        return new AuthResponse(
            "Login erfolgreich",
            user.getId(),
            user.getName(),
            user.getEmail()
        );
    }
}
