package com.thuvien.backend.controller;

import com.thuvien.backend.repository.BookRepository;
import com.thuvien.backend.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    
    @GetMapping("/thongke")
    public Map<String, Long> getThongKe() {
        Map<String, Long> stats = new HashMap<>();

        long totalBooks = bookRepository.count();
        stats.put("totalBooks", totalBooks);

        long totalUsers = userRepository.count();
        stats.put("totalUsers", totalUsers);

        stats.put("totalPosts", 0L);

        return stats;
    }
}