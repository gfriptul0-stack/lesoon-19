package com.impact.lessons.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private final UserService userService = new userService();

    @PostMapping("/users/create")
    public User createUser(@RequestBody User user){

        return userService.createUser(user);
    }


@GetMapping("/users/get_all")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
}
}
