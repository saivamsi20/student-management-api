package com.stdmngAPI.student_management.Repository;

import com.stdmngAPI.student_management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Integer> {


    Optional<Student> findTopByOrderByMarksDesc();
}
