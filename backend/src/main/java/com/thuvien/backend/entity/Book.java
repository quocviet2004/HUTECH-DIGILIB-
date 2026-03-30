package com.thuvien.backend.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "books")
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(length = 150)
    private String author;

    @Column(name = "publish_year")
    private Integer publishYear;

    @Column(length = 100)
    private String category;

    @Column(name = "page_count")
    private Integer pageCount;

    @Column(length = 50)
    private String language;

    @Column(length = 150)
    private String publisher;

    @Column(length = 20)
    private String status = "AVAILABLE";

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String content;

    @JsonProperty("image_link")
    @Column(name = "image_link", length = 500)
    private String imageLink;

    @JsonProperty("is_copyrighted")
    @Column(name = "is_copyrighted")
    private boolean isCopyrighted = false;

    @Column(name = "is_premium", columnDefinition = "boolean default false")
    private Boolean isPremium = false;

    public Boolean getIsPremium() {
        return isPremium;
    }

    public void setIsPremium(Boolean isPremium) {
        this.isPremium = isPremium;
    }

    @Column(name = "view_count", columnDefinition = "int default 0")
    private Integer viewCount = 0;
    private Double rating = 0.0;

    @Column(name = "rating_count", columnDefinition = "int default 0")
    private Integer ratingCount = 0;


    public Integer getViewCount() {
        return viewCount;
    }

    public void setViewCount(Integer viewCount) {
        this.viewCount = viewCount;
    }

    @Column(name = "is_suggested", columnDefinition = "boolean default false")
    private Boolean isSuggested = false;

    public Boolean getIsSuggested() {
        return isSuggested;
    }

    public void setIsSuggested(Boolean isSuggested) {
        this.isSuggested = isSuggested;
    }
}