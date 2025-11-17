package com.example.one_many.controller;

import com.example.one_many.model.Users;
import com.example.one_many.service.UserService;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping("/")
    String home(){
        return "user home page";
    }
    @GetMapping("/users")
    public List<Users> getUsers(){
        return userService.getAllUser();
    }
    @PostMapping("/adduser")
    public Users addUser(@RequestBody Users user){
        return userService.addUser(user);
    }
    
}
