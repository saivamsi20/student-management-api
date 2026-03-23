package com.stdmngAPI.student_management.controller;

import com.stdmngAPI.student_management.entity.Student;
import com.stdmngAPI.student_management.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@Valid @RequestBody Student studentDetails)
    {
        return studentService.createStudent(studentDetails);
    }

    @GetMapping
    public List<Student> getAllStudents()
    {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id)
    {
        return studentService.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Student updateStudentById(@PathVariable Long id, @Valid @RequestBody Student studentDetails)
    {
        return studentService.updateStudent(id, studentDetails);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudentById(@PathVariable Long id)
    {
        studentService.deleteStudentById(id);
    }

    @GetMapping("/topper")
    public  Student getSTopper()
    {
        return studentService.getTopper();
    }


}
