package com.thuvien.backend.controller;

import com.thuvien.backend.entity.News;
import com.thuvien.backend.repository.NewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/news")
public class NewsController {

    @Autowired
    private NewsRepository newsRepository;

    @GetMapping("/danhsach")
    public List<News> getAllNews() {
        return newsRepository.findAllByOrderByCreatedAtDesc();
    }

    @PostMapping("/them")
    public News addNews(@RequestBody News news) {
        return newsRepository.save(news);
    }

    @GetMapping("/{id}")
    public News getNewsById(@PathVariable Integer id) {
        return newsRepository.findById(id).orElse(null);
    }
    @DeleteMapping("/xoa/{id}")
    public String deleteNews(@PathVariable Integer id) {
        newsRepository.deleteById(id);
        return "Đã xóa tin tức thành công!";
    }
}