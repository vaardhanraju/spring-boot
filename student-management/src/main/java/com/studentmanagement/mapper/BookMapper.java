package com.studentmanagement.mapper;

import com.studentmanagement.dto.BookResponse;
import com.studentmanagement.model.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    public BookResponse toResponse(Book book) {
        BookResponse response = new BookResponse();

        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setPublicationYear(book.getPublicationYear());

        return response;
    }
}
