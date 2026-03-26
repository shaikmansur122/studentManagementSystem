package com.mansur.studentapp.controller;

import com.mansur.studentapp.model.Student;
import com.mansur.studentapp.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

import java.util.List;
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public Student addStudent( @Valid @RequestBody Student s) {
        return service.addStudent(s);
    }

    // READ ALL
    @GetMapping
    public List<Student> getAll() {
        return service.getAllStudents();
    }
     @GetMapping("/search")
public List<Student> search(@RequestParam(required = false) String name) {
         System.out.println("🔥 SEARCH API HIT: " + name);
    if (name == null) {
        return service.getAllStudents();
    }

    return service.searchByName(name);
}

    // READ BY ID
   @GetMapping("/{id:\\d+}")
public Student getById(@PathVariable int id) {
    return service.getStudentById(id);
}

    // UPDATE
    @PutMapping("/{id}")
    public Student update( @PathVariable int id, @RequestBody Student s) {
        return service.updateStudent(id, s);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.deleteStudent(id);
        return "Deleted Successfully";
    }

    @GetMapping("/page")
public Page<Student> getPaginatedStudents(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String direction
) {
    return service.getStudentsWithPagination(page, size, sortBy, direction);
}
@GetMapping("/filter")
public List<Student> filter(
        @RequestParam(required = false) Integer age,
        @RequestParam(required = false) String course
) {
    return service.filterStudents(age, course);
}

}