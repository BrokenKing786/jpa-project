package com.abhinav.jpa_project.service;

import com.abhinav.jpa_project.entity.User;
import com.abhinav.jpa_project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {

    User saveUser(User user);

    User updateUser(User user, int id);

    void deleteUser(int userId);

    List<User> getAllUser();

    User getUser(int userId);


}
