package com.thuvien.backend.repository;

import com.thuvien.backend.entity.Book;
import com.thuvien.backend.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Integer> {

    List<Review> findByBook(Book book);

}