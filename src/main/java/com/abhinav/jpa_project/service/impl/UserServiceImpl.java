package com.abhinav.jpa_project.service.impl;

import com.abhinav.jpa_project.entity.User;
import com.abhinav.jpa_project.repository.UserRepository;
import com.abhinav.jpa_project.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);


    @Override
    public User saveUser(User user) {
        User savedUser = userRepository.save(user);
        logger.info("Saved User is {}", savedUser.getId());
        return savedUser;

    }

    @Override
    public User updateUser(User user, int id) {
      User oldUser=userRepository.findById(id).orElseThrow(()-> new RuntimeException("user not there"));
      oldUser.setAge(user.getAge());
      oldUser.setName(user.getName());
      return userRepository.save(oldUser);
    }

    @Override
    public void deleteUser(int userId) {

        User user=userRepository.findById(userId).orElseThrow(()-> new RuntimeException("no user found with "+userId));
        userRepository.delete(user);
        logger.info("user is deleted");

    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(int userId) {
        return userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User Id not found!!"));
    }
}
