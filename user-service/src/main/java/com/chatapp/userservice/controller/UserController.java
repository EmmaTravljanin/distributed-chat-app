package com.chatapp.userservice.controller;

import com.chatapp.userservice.model.User;
import com.chatapp.userservice.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    @PutMapping("/users/{id}")
    public User updateUser(
            @PathVariable String id,
            @RequestBody User updatedUser
    ) {

        User user = userRepository.findById(id)
                .orElseThrow();

        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());

        return userRepository.save(user);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(
            @PathVariable String id
    ) {
        userRepository.deleteById(id);
    }
}