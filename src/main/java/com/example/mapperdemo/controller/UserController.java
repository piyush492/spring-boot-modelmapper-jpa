package com.example.mapperdemo.controller;


import com.example.mapperdemo.model.UserDTO;
import com.example.mapperdemo.model.UserEntity;
import com.example.mapperdemo.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/users")
    public UserDTO createUser(@RequestBody UserEntity user){
        return userService.saveUser(user);

    }

    @GetMapping
    public UserDTO quickAdd(@RequestParam String name, @RequestParam String email, @RequestParam String pass){
        return userService.saveUser(new UserEntity(name, email, pass));
    }

    @GetMapping("/users")
    public List<UserDTO> getUsers(){
        return userService.getAllUsers();

    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable int id){
        return userService.deleteUser(id);
    }

}
