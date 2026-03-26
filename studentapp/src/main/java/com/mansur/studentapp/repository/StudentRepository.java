package com.mansur.studentapp.repository;

import com.mansur.studentapp.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findByNameContainingIgnoreCase(String name);
    List<Student> findByAge(int age);

List<Student> findByCourseContainingIgnoreCase(String course);

List<Student> findByAgeAndCourseContainingIgnoreCase(int age, String course);
}