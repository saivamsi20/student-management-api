package com.stdmngAPI.student_management.service;

import com.stdmngAPI.student_management.Repository.StudentRepository;
import com.stdmngAPI.student_management.entity.Student;
import com.stdmngAPI.student_management.exception.StudentNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    public StudentRepository repository;

    public Student createStudent(Student student){
        return repository.save(student);
    }

    public List<Student> getAllStudents(){
        return repository.findAll();
    }

    public Student getStudentById(Long id){
        return repository.findById(Math.toIntExact(id)).orElseThrow(() -> new StudentNotFoundException("Student not found with id: "+ id));
    }

    public Student updateStudent(Long id, Student studentDetails){
        Student student = getStudentById(id);
        student.setName(studentDetails.getName());
        student.setEmail(studentDetails.getEmail());
        student.setMarks(studentDetails.getMarks());
        return repository.save(student);
    }

    public void deleteStudentById(Long id){
        Student student = getStudentById(id);
        repository.delete(student);
    }

    public Student getTopper() {
        return repository.findTopByOrderByMarksDesc() // <-- D-E-S-C
                .orElseThrow(() -> new StudentNotFoundException("No students found in the database."));
    }
}
