package com.studentmanagement.controller;

import com.studentmanagement.dto.BookResponse;
import com.studentmanagement.dto.CreateBook;
import com.studentmanagement.dto.StudentResponse;
import com.studentmanagement.dto.UpdateBook;
import com.studentmanagement.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<BookResponse> createBook(@Valid @RequestBody CreateBook request) {
        BookResponse response = bookService.createBook(request);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("{id}")
    public ResponseEntity<BookResponse> getBookById(@PathVariable Long id) {
        BookResponse response = bookService.getBookById(id);
        return ResponseEntity.ok().body(response);
    }

    @PatchMapping("{id}")
    public ResponseEntity<BookResponse> updateBookById(@Valid @RequestBody UpdateBook request, @PathVariable Long id) {
        BookResponse response = bookService.updateBookById(request, id);;
        return ResponseEntity.ok().body(response);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteBookById(@PathVariable Long id) {
        bookService.deleteBookById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("{bookId}/owner")
    public ResponseEntity<StudentResponse> getBookOwner(@PathVariable Long bookId) {
        StudentResponse response = bookService.getBookOwner(bookId);
        return ResponseEntity.ok().body(response);
    }
}
