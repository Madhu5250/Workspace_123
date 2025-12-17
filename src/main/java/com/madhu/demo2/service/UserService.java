package com.madhu.demo2.service;


import java.util.List;

import com.madhu.demo2.model.User;

public interface UserService {
    //method for CURD ops
    User createUser(User user);
     List<User> getAllUsers();
    User updateUserById(Long id, User user);
    void deleteUserById(Long id);

    
} 