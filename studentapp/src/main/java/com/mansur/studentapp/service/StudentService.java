package com.mansur.studentapp.service;

import com.mansur.studentapp.model.Student;
import com.mansur.studentapp.repository.StudentRepository;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.*;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student addStudent(Student s) {
        return repo.save(s);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student getStudentById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public Student updateStudent(int id, Student s) {
        s.setId(id);
        return repo.save(s);
    }

    public void deleteStudent(int id) {
        repo.deleteById(id);
    }

    public List<Student> searchByName(String name) {
    return repo.findByNameContainingIgnoreCase(name);
    }
    public Page<Student> getStudentsWithPagination(int page, int size, String sortBy, String direction) {

    Sort sort = direction.equalsIgnoreCase("desc") ?
            Sort.by(sortBy).descending() :
            Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return repo.findAll(pageable);
    }
    public List<Student> filterStudents(Integer age, String course) {

    if (age != null && course != null) {
        return repo.findByAgeAndCourseContainingIgnoreCase(age, course);
    }

    if (age != null) {
        return repo.findByAge(age);
    }

    if (course != null) {
        return repo.findByCourseContainingIgnoreCase(course);
    }

    return repo.findAll();
}
}