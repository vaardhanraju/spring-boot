package com.studentmanagement.repository;

import com.studentmanagement.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByStudent_Id(Long studentId);
}
