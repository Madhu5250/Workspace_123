package com.madhu.demo2.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.madhu.demo2.model.User;
import com.madhu.demo2.repository.UserRepository;
import com.madhu.demo2.service.UserService;


@Service
public class UserServiceImp implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
        
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUserById(Long id, User user) {
        Optional<User> existingUser = userRepository.findById(id);
        if(existingUser.isPresent()){
            User isUser = existingUser.get();
            isUser.setName(user.getName());
            isUser.setEmail(user.getEmail());
            isUser.setPassword(user.getPassword());
            isUser.setRole(user.getRole());
            return userRepository.save(isUser);
        }
        return null;
    }

    @Override
    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }
    
}
