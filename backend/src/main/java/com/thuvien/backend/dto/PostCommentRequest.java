package com.thuvien.backend.dto;

import lombok.Data;

@Data
public class PostCommentRequest {
    private String email;     
    private Integer postId;   
    private String content;   