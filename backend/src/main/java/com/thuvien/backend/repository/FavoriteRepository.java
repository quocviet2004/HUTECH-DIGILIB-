package com.thuvien.backend.repository;

import com.thuvien.backend.entity.Book;
import com.thuvien.backend.entity.Favorite;
import com.thuvien.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Integer> {

    Optional<Favorite> findByUserAndBook(User user, Book book);

    List<Favorite> findByUser(User user);
}