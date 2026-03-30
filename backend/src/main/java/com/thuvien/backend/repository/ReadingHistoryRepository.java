// Giữ dòng package của bạn
package com.thuvien.backend.repository;

import com.thuvien.backend.entity.Book;
import com.thuvien.backend.entity.ReadingHistory;
import com.thuvien.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReadingHistoryRepository extends JpaRepository<ReadingHistory, Integer> {

    List<ReadingHistory> findByUser(User user);

    Optional<ReadingHistory> findByUserAndBook(User user, Book book);
}