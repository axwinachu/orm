package com.example.one_many.service;

import com.example.one_many.model.Users;
import com.example.one_many.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.util.List;
@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    public List<Users> getAllUser() {
        return userRepository.findAll();
    }

    public Users addUser(Users users) {
        userRepository.save(users);
        return users;
    }
}
