package com.restapi.practice.controller;

import com.restapi.practice.entity.User;
import com.restapi.practice.exception.ResourceNoFoundException;
import com.restapi.practice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return this.userRepository.findAll();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable (value = "id") long userId) {
        return this.userRepository.findById(userId).orElseThrow(() -> new ResourceNoFoundException("User not found with id: " + userId));
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return this.userRepository.save(user);
    }

    @PutMapping("/{id}")
    public User updateUser(@RequestBody User user, @PathVariable (value = "id") long userId) {
        User existingUser =  this.userRepository.findById(userId).orElseThrow(() -> new ResourceNoFoundException("User not found with id: " + userId));
        existingUser.setFirstName(user.getFirstName());
        existingUser.setLastName(user.getLastName());
        existingUser.setEmail(user.getEmail());
        return this.userRepository.save(existingUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<User> deleteUser(@PathVariable(value = "id") long userId) {
        User existingUser =  this.userRepository.findById(userId).orElseThrow(() -> new ResourceNoFoundException("User not found with id: " + userId));
        this.userRepository.delete(existingUser);
        return ResponseEntity.ok().build();
    }

}
