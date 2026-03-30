package com.thuvien.backend.controller;

import com.thuvien.backend.dto.FavoriteRequest;
import com.thuvien.backend.entity.Book;
import com.thuvien.backend.entity.Favorite;
import com.thuvien.backend.entity.User;
import com.thuvien.backend.repository.BookRepository;
import com.thuvien.backend.repository.FavoriteRepository;
import com.thuvien.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {

    @Autowired private FavoriteRepository favoriteRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private BookRepository bookRepository;

   
    @PostMapping("/toggle")
    public String toggleFavorite(@RequestBody FavoriteRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);
        Book book = bookRepository.findById(request.getBookId()).orElse(null);

        if (user == null || book == null) {
            return "Lỗi: Không tìm thấy tài khoản hoặc cuốn sách này!";
        }
\
        Favorite yeuThich = favoriteRepository.findByUserAndBook(user, book).orElse(null);

        if (yeuThich != null) {
\            favoriteRepository.delete(yeuThich);
            return "Đã xóa sách khỏi danh sách yêu thích! (Trái tim trắng)";
        } else {
\            Favorite timMoi = new Favorite();
            timMoi.setUser(user);
            timMoi.setBook(book);
            favoriteRepository.save(timMoi);
            return "Đã thêm sách vào danh sách yêu thích! (Trái tim đỏ)";
        }
    }

\\\    @GetMapping("/danhsach")
    public List<Favorite> danhSachYeuThich(@RequestParam String email) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) return null;

        return favoriteRepository.findByUser(user);
    }
}