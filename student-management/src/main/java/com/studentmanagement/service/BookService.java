package com.studentmanagement.service;

import com.studentmanagement.dto.*;
import com.studentmanagement.exception.BookNotFoundException;
import com.studentmanagement.model.Book;
import com.studentmanagement.repository.BookRepository;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Create new book
    public BookResponse createBook(CreateBook request) {
        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setPublicationYear(request.getPublicationYear());

        return mapToBook(bookRepository.save(book));
    }

    // Get book by id
    public BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not exist with ID"));

        return mapToBook(book);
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

        return mapToBook(response);
    }


    // Delete book by id
    public void deleteBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not exist with ID"));

        bookRepository.deleteById(id);
    }

    private BookResponse mapToBook(Book book) {
        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setPublicationYear(book.getPublicationYear());
        return response;
    }

}