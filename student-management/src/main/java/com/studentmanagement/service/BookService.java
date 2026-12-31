package com.studentmanagement.service;

import com.studentmanagement.dto.*;
import com.studentmanagement.exception.BookNotAssociatedException;
import com.studentmanagement.exception.BookNotFoundException;
import com.studentmanagement.exception.StudentNotAssociatedException;
import com.studentmanagement.mapper.BookMapper;
import com.studentmanagement.model.Book;
import com.studentmanagement.repository.BookRepository;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;
    private final StudentService studentService;

    public BookService(BookRepository bookRepository, BookMapper bookMapper, StudentService studentService) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
        this.studentService = studentService;
    }

    // Create new book
    public BookResponse createBook(CreateBook request) {
        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setPublicationYear(request.getPublicationYear());

        return bookMapper.toResponse(bookRepository.save(book));
    }

    // Get book by id
    public BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not exist with ID"));

        return bookMapper.toResponse(book);
    }

    // Update book by id
    public BookResponse updateBookById(UpdateBook request, Long id) {
        Book dbBook = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not exist with ID"));

        if (request.getTitle() != null) {
            dbBook.setTitle(request.getTitle());
        }

        if (request.getAuthor() != null) {
            dbBook.setAuthor(request.getAuthor());
        }

        if (request.getPublicationYear() != null) {
            dbBook.setPublicationYear(request.getPublicationYear());
        }

        Book response = bookRepository.save(dbBook);

        return bookMapper.toResponse(response);
    }

    // Delete book by id
    public void deleteBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not exist with ID"));

        bookRepository.deleteById(id);
    }

    // Get book owner
    public StudentResponse getBookOwner(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException("Book not exist with ID"));
        if (book.getStudent() == null) {
            throw new StudentNotAssociatedException("No student is associated with Book ID " + bookId);
        }
        return studentService.getStudentById(book.getStudent().getId());
    }
}