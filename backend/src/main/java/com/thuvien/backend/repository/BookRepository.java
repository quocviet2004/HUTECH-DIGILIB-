package com.thuvien.backend.repository;

import com.thuvien.backend.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    List<Book> findByTitleContainingIgnoreCase(String title);

    List<Book> findTop5ByOrderByIdDesc();

    List<Book> findByIsSuggestedTrue();
}