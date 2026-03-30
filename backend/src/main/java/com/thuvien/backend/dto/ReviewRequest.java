package com.thuvien.backend.dto;

import lombok.Data;

@Data
public class ReviewRequest {
    private String email;     
    private Integer bookId;  
    private Integer rating;  
    private String comment;  