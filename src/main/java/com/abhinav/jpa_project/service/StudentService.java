package com.abhinav.jpa_project.service;

import com.abhinav.jpa_project.entity.Student;

import java.util.List;

public interface StudentService {
    Student createStudent(Student student);
    void updateStudent(Student student, int studentId);
    void updateStudentName(int studentId, String newName);
    Student findByStudentName(String name);
    List<Student> allStudentsOtherThan(String name);
    List<Student> topperStudents();
    Student findByNameStartingWith(String prefix);
    List<Student> findByPattern(String pattern);
    void createMultipleStudents(List<Student> students);
    List<Student> getAllTopper();
    Student getStudentById(int id);
    List<Student> getStudentByNativeSqQuery(String bio);
    int updateStudentBioById(Integer id,String bio);



}
