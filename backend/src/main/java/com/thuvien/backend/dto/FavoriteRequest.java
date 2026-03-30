package com.thuvien.backend.dto;

import lombok.Data;

@Data
public class FavoriteRequest {
    private String email;
    private Integer bookId;
}