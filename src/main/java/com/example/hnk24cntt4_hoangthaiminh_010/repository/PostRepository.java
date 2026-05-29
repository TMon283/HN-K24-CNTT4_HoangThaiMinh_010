package com.example.hnk24cntt4_hoangthaiminh_010.repository;

import com.example.hnk24cntt4_hoangthaiminh_010.model.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
}
