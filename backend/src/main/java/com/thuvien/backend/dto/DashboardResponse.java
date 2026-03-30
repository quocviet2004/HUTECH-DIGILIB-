package com.thuvien.backend.dto;

import lombok.Data;

@Data
public class DashboardResponse {
    private long totalUsers;     
    private long totalBooks;      
    private long totalPosts;      
    private long totalReviews;   
}