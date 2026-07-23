package com.abhinav.jpa_project;

import com.abhinav.jpa_project.entity.Address;
import com.abhinav.jpa_project.entity.Laptop;
import com.abhinav.jpa_project.entity.Student;
import com.abhinav.jpa_project.entity.User;
import com.abhinav.jpa_project.service.StudentService;
import com.abhinav.jpa_project.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class JpaProjectApplication implements CommandLineRunner {
    Logger logger = LoggerFactory.getLogger(JpaProjectApplication.class);

    @Autowired
    private StudentService studentService;

    public static void main(String[] args) {
        SpringApplication.run(JpaProjectApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        int pornstar = studentService.updateStudentBioById(6, "pornstar");
        System.out.println(pornstar);



    }
}