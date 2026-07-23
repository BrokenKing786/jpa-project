package com.abhinav.jpa_project.service.impl;

import com.abhinav.jpa_project.entity.Student;
import com.abhinav.jpa_project.repository.StudentRepository;
import com.abhinav.jpa_project.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public void updateStudent(Student student, int studentId) {

    }

//    @Transactional
    @Override
    public void updateStudentName(int studentId, String newName) {
        Student student = studentRepository.findById(studentId).orElse(null);

        student.getAddressList().size();

//        if (student != null) {
//            // Because of @Transactional, setting the name will automatically save it to the DB at the end of the method
//            student.setName(newName);
//
////             To test rollback, we can intentionally throw a RuntimeException here
//             if (newName.equals("error")) {
//                 throw new RuntimeException("Intentional Exception for testing rollback");
//             }
//        }
    }

    @Override
    public Student findByStudentName(String name) {
       return studentRepository.findByName(name);
    }

    @Override
    public List<Student> allStudentsOtherThan(String name) {
        return studentRepository.findByNameIsNot(name);
    }

    @Override
    public List<Student> topperStudents() {
        return studentRepository.findByTopperTrue();
    }

    @Override
    public Student findByNameStartingWith(String prefix) {
       return studentRepository.findByNameStartingWith(prefix);
    }

    @Override
    public List<Student> findByPattern(String pattern) {
        return studentRepository.findByNameLike(pattern);
    }

    @Override
    public void createMultipleStudents(List<Student> students) {
        studentRepository.saveAll(students);
    }

    @Override
    public List<Student> getAllTopper() {
        return studentRepository.findAllTopper();
    }

    @Override
    public Student getStudentById(int id) {
        return studentRepository.getStudentById(id);
    }

    @Override
    public List<Student> getStudentByNativeSqQuery(String bio) {
        return studentRepository.getUsingNativeQuery(bio);
    }

    @Override
    public int updateStudentBioById(Integer id,String bio) {
        return studentRepository.updateStudentBio(6,bio);
    }

}
