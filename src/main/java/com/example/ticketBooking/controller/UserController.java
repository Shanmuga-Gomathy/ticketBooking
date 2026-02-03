package com.example.ticketBooking.controller;
import com.example.ticketBooking.model.User;
import com.example.ticketBooking.service.UserService;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1")
public class UserController {

    private final UserService userService;

    //constructor Injection
    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("user/{id}")
    public User getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }

    @PostMapping("/user")
    public User createUser(@RequestBody User user){
        return userService.createUser(user);
    }

    @PutMapping("user/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @PatchMapping("user/{id}")
    public User patchUser(@PathVariable Long id, @RequestBody User user) {
        return userService.patchUser(id, user);
    }

    @DeleteMapping("user/{id}")
    public String deleteUser(@PathVariable Long id) {
        if (userService.deleteUser(id)) {
            return "Deleted successfully";
        }
        return "User not found";
    }



}
