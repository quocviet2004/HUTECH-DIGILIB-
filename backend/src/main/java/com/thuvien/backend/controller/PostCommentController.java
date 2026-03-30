package com.thuvien.backend.controller;

import com.thuvien.backend.dto.PostCommentRequest;
import com.thuvien.backend.entity.Post;
import com.thuvien.backend.entity.PostComment;
import com.thuvien.backend.entity.User;
import com.thuvien.backend.repository.PostCommentRepository;
import com.thuvien.backend.repository.PostRepository;
import com.thuvien.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/post-comments")
public class PostCommentController {

    @Autowired private PostCommentRepository postCommentRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private PostRepository postRepository;

    @PostMapping("/dang")
    public String dangComment(@RequestBody PostCommentRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);
        Post post = postRepository.findById(request.getPostId()).orElse(null);

        if (user == null || post == null) {
            return "Lỗi: Tài khoản hoặc bài viết không tồn tại!";
        }

        PostComment commentMoi = new PostComment();
        commentMoi.setUser(user);
        commentMoi.setPost(post);
        commentMoi.setContent(request.getContent());

        postCommentRepository.save(commentMoi);

        return "Đã thêm bình luận thành công!";
    }

    @GetMapping("/danhsach")
    public List<PostComment> xemCommentCuaBaiViet(@RequestParam Integer postId) {

        Post post = postRepository.findById(postId).orElse(null);
        if (post == null) return null;

        return postCommentRepository.findByPostOrderByCreatedAtAsc(post);
    }
}