package com.thuvien.backend.controller;

import com.thuvien.backend.dto.PostRequest;
import com.thuvien.backend.entity.Post;
import com.thuvien.backend.entity.User;
import com.thuvien.backend.repository.PostRepository;
import com.thuvien.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/posts")
@CrossOrigin("*")
public class PostController {

    @Autowired private PostRepository postRepository;
    @Autowired private UserRepository userRepository;
    @PostMapping("/dangbai")
    public String dangBaiViet(@RequestBody PostRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);
        if (user == null) {
            return "Lỗi: Không tìm thấy tài khoản người đăng!";
        }

        Post baiMoi = new Post();
        baiMoi.setUser(user);
        baiMoi.setTitle(request.getTitle());
        baiMoi.setContent(request.getContent());

        postRepository.save(baiMoi);

        return "Đăng bài viết thành công: " + request.getTitle();
    }

    @GetMapping("/danhsach")
    public List<Post> xemBangTin() {
        return postRepository.findAllByOrderByCreatedAtDesc();
    }
    @PostMapping("/tao")
    public ResponseEntity<?> taoBaiVietMoi(@RequestBody Post baiVietMoi) {
        try {

            Post daLuu = postRepository.save(baiVietMoi);

            return ResponseEntity.ok(daLuu);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Lỗi không thể lưu bài viết!");
        }
    }

    @DeleteMapping("/xoa/{id}")
    public String xoaBaiViet(@PathVariable Integer id) {
        if (!postRepository.existsById(id)) {
            return "Lỗi: Bài viết không tồn tại!";
        }
        postRepository.deleteById(id);
        return "Đã xóa bài viết số: " + id;
    }
}