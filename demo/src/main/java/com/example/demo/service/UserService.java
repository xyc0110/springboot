package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void saveUser(User user) {
        userRepository.save(user);
    }

    // 注册用户
    public void registerUser(User user) throws Exception {
        Optional<User> existingUser = userRepository.findByUsername(user.getUsername());
        if (existingUser.isPresent()) {
            throw new Exception("用户名已存在");
        }

        // 默认角色 customer
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("customer");
        }
        userRepository.save(user);
    }

    // 登录验证，增加 role
    public boolean validateUser(String username, String password, String role) {
        Optional<User> user = userRepository.findByUsername(username);
        return user.isPresent()
                && user.get().getPassword().equals(password)
                && user.get().getRole().equals(role);
    }

    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}

