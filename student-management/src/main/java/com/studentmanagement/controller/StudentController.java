package com.studentmanagement.controller;

import com.studentmanagement.dto.CreateStudent;
import com.studentmanagement.dto.StudentResponse;
import com.studentmanagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(@Valid @RequestBody CreateStudent request) {
        StudentResponse response = studentService.createStudent(request);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAllStudents() {
        List<StudentResponse> responseList = studentService.getAllStudents();
        return ResponseEntity.ok().body(responseList);
    }
}
