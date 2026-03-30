package com.thuvien.backend.repository;

import com.thuvien.backend.entity.Post;
import com.thuvien.backend.entity.PostComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostCommentRepository extends JpaRepository<PostComment, Integer> {

    List<PostComment> findByPostOrderByCreatedAtAsc(Post post);

}