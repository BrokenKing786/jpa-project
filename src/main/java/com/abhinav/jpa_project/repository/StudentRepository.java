package com.abhinav.jpa_project.repository;

import com.abhinav.jpa_project.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    Student findByName(String name);

    List<Student> findByNameIsNot(String name);

    List<Student> findByTopperTrue();

    Student findByNameStartingWith(String prefix);

    String pattern = "gangster%";

    List<Student> findByNameLike(String pattern);

    @Query("select  s from Student s where s.topper=true")
    List<Student> findAllTopper();

    @Query("select s from Student s where s.studentId=:studentId")
    Student getStudentById(@Param("studentId") int id);


    @Query(value = "select * from student where student_bio=:bio", nativeQuery = true)
    List<Student> getUsingNativeQuery(@Param("bio") String bio);

    @Transactional
    @Modifying
    @Query(value = "update student set student_bio = :bio where student_id = :id", nativeQuery = true)
    int updateStudentBio(@Param("id") Integer id, @Param("bio") String bio);

}