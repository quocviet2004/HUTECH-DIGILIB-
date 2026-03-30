package com.thuvien.backend.dto;

import lombok.Data;

@Data
public class PostRequest {
    private String email;    
    private String title;   
    private String content;  
}