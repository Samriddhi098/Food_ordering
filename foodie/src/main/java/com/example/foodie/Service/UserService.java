package com.example.foodie.Service;

import com.example.foodie.Entity.User;
import com.example.foodie.Repo.UserRepository;
import com.example.foodie.dto.SignupRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public UserService(UserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public User signup(SignupRequest req) {
        if (repo.existsByUsername(req.getUsername()))
            throw new RuntimeException("Username already exists");
        if (repo.existsByEmail(req.getEmail()))
            throw new RuntimeException("Email already exists");

        User u = User.builder()
                .username(req.getUsername())
                .email(req.getEmail())
                .password(encoder.encode(req.getPassword()))
                .build();
        return repo.save(u);
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public User getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public User create(User user) {
        if (repo.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

    public User update(Long id, User user) {
        User existing = repo.findById(id).orElseThrow();
        existing.setUsername(user.getUsername());
        existing.setEmail(user.getEmail());
        existing.setPassword(encoder.encode(user.getPassword()));
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Optional<User> findByEmailAndPassword(String email, String password) {
        return repo.findByEmailAndPassword(email, password);
    }
}