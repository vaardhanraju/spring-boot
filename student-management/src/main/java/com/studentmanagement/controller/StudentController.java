package com.studentmanagement.controller;

import com.studentmanagement.dto.BookResponse;
import com.studentmanagement.dto.CreateStudent;
import com.studentmanagement.dto.StudentResponse;
import com.studentmanagement.dto.UpdateStudent;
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

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable Long id) {
        StudentResponse response = studentService.getStudentById(id);
        return ResponseEntity.ok().body(response);
    }

    @PatchMapping("{id}")
    public ResponseEntity<StudentResponse> updateStudent(@Valid @RequestBody UpdateStudent request, @PathVariable Long id) {
        StudentResponse response = studentService.updateStudent(request, id);
        return ResponseEntity.ok().body(response);
    }

    @PostMapping("{studentId}/books/{bookId}")
    public ResponseEntity<Void> assignBookToStudent(@PathVariable Long studentId, @PathVariable Long bookId) {
        studentService.assignBookToStudent(studentId, bookId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("{studentId}/books")
    public ResponseEntity<List<BookResponse>> getBooksOfStudent(@PathVariable Long studentId) {
        List<BookResponse> responseList = studentService.getBooksOfStudent(studentId);
        return ResponseEntity.ok().body(responseList);
    }

    @DeleteMapping("{studentId}/books/{bookId}")
    public ResponseEntity<Void> deleteBookOfStudent(@PathVariable Long studentId, @PathVariable Long bookId) {
        studentService.deleteBookOfStudent(studentId, bookId);
        return ResponseEntity.noContent().build();
    }
}
