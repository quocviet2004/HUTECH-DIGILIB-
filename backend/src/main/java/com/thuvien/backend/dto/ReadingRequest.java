package com.thuvien.backend.dto;
import lombok.Data;

@Data
public class ReadingRequest {
    private String email;
    private Integer bookId;
    private Integer currentPage;
    private Integer totalPages;
}