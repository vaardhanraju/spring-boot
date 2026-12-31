package com.studentmanagement.service;

import com.studentmanagement.dto.BookResponse;
import com.studentmanagement.dto.CreateStudent;
import com.studentmanagement.dto.StudentResponse;
import com.studentmanagement.dto.UpdateStudent;
import com.studentmanagement.exception.*;
import com.studentmanagement.model.Book;
import com.studentmanagement.model.Student;
import com.studentmanagement.repository.BookRepository;
import com.studentmanagement.repository.StudentRepository;
import jakarta.validation.constraints.Null;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final BookRepository bookRepository;
    private final BookService bookService;

    public StudentService(StudentRepository studentRepository, BookRepository bookRepository, BookService bookService) {
        this.studentRepository = studentRepository;
        this.bookRepository = bookRepository;
        this.bookService = bookService;
    }

    // Create new student
    public StudentResponse createStudent(CreateStudent request) {
        Student student = new Student();

        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException("Email already exists");
        }

        if (studentRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new DuplicatePhoneException("Phone number already exists");
        }

        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setPhoneNumber(request.getPhoneNumber());

        return mapToStudent(studentRepository.save(student));
    }

    // Get all students
    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToStudent)
                .toList();
    }

    // Get student by id
    public StudentResponse getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not exist with ID"));
        return mapToStudent(student);
    }

    // Update student by id
    public StudentResponse updateStudent(UpdateStudent request, Long id) {
        Student dbStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not exist with ID"));

        if(request.getFirstName() != null) {
            dbStudent.setFirstName(request.getFirstName());
        }

        if(request.getLastName() != null) {
            dbStudent.setLastName(request.getLastName());
        }

        if(request.getDateOfBirth() != null) {
            dbStudent.setDateOfBirth(request.getDateOfBirth());
        }

        if(request.getPhoneNumber() != null) {
            dbStudent.setPhoneNumber(request.getPhoneNumber());
        }

        return mapToStudent(studentRepository.save(dbStudent));
    }

    // Delete student by id
    public void deleteStudentById(Long id) {
        Student dbStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not exist with ID"));
        studentRepository.delete(dbStudent);
    }

    // Assign student to book
    public void assignBookToStudent(Long studentId, Long bookId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new StudentNotFoundException("Student not exist with ID"));
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new BookNotFoundException("Book not exist with ID"));

        book.setStudent(student);
        bookRepository.save(book);
    }

    // Retrieve books of student
    public List<BookResponse> getBooksOfStudent(Long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new StudentNotFoundException("Student not exist with ID"));

        List<BookResponse> response = bookRepository.findByStudent_Id(studentId).stream().map(this.bookService::mapToBook).toList();

        return response;
    }

    // Delete book of student
    public void deleteBookOfStudent(Long studentId, Long bookId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new StudentNotFoundException("Student not exist with ID"));
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new BookNotFoundException("Book not exist with ID"));

        if (book.getStudent() == null || !Objects.equals(book.getStudent().getId(), student.getId())) {
            throw new BookNotAssociatedException("Book with ID " + bookId + " is not associated with Student with ID " + studentId);
        }
        book.setStudent(null);
        bookRepository.save(book);
    }

    private StudentResponse mapToStudent(Student student) {
        StudentResponse response = new StudentResponse();
        response.setId(student.getId());
        response.setFirstName(student.getFirstName());
        response.setLastName(student.getLastName());
        response.setEmail(student.getEmail());
        response.setDateofBirth(student.getDateOfBirth());
        response.setPhoneNumber(student.getPhoneNumber());
        return response;
    }
}
