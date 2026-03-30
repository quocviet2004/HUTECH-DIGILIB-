package com.thuvien.backend.controller;

import com.thuvien.backend.dto.ReviewRequest;
import com.thuvien.backend.entity.Book;
import com.thuvien.backend.entity.Review;
import com.thuvien.backend.entity.User;
import com.thuvien.backend.repository.BookRepository;
import com.thuvien.backend.repository.ReviewRepository;
import com.thuvien.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewRepository reviewRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BookRepository bookRepository;

    @PostMapping("/dang")
    public String dangBinhLuan(@RequestBody ReviewRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);
        if (user == null) return "Lỗi: Không tìm thấy tài khoản!";

        Book book = bookRepository.findById(request.getBookId()).orElse(null);
        if (book == null) return "Lỗi: Cuốn sách này không tồn tại!";

        if (request.getRating() < 1 || request.getRating() > 5) {
            return "Lỗi: Số sao đánh giá phải từ 1 đến 5!";
        }

        Review baiDanhGia = new Review();
        baiDanhGia.setUser(user);
        baiDanhGia.setBook(book);
        baiDanhGia.setRating(request.getRating());
        baiDanhGia.setComment(request.getComment());

        reviewRepository.save(baiDanhGia);

        return "Cảm ơn bạn đã đánh giá " + request.getRating() + " sao cho cuốn sách!";
    }

    @GetMapping("/danhsach")
    public List<Review> xemBinhLuanCuaSach(@RequestParam Integer bookId) {

        Book book = bookRepository.findById(bookId).orElse(null);
        if (book == null) return null;

        return reviewRepository.findByBook(book);
    }
}