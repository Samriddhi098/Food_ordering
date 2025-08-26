package com.example.foodie.controller;

import com.example.foodie.Entity.User;
import com.example.foodie.Service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // CREATE - Remove this as signup is handled by AuthController
    @PostMapping
    public ResponseEntity<User> create(@RequestBody User user) {
        User savedUser = service.create(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    // READ all
    @GetMapping
    public List<User> getAll() {
        return service.getAll();
    }

    // READ one
    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User user) {
        return service.update(id, user);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}