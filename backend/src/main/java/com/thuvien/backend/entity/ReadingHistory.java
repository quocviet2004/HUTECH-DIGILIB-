// Nhớ giữ dòng package của bạn nhé
package com.thuvien.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "reading_history")
@Data
public class ReadingHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;


    @Column(name = "current_page")
    private Integer currentPage = 0;

    @Column(name = "progress_percent")
    private Integer progressPercent = 0;

    @Column(name = "last_read_time")
    private LocalDateTime lastReadTime;

    @Column(name = "is_bookmarked")
    private Boolean isBookmarked = false;
}