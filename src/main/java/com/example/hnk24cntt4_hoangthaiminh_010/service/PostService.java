package com.example.hnk24cntt4_hoangthaiminh_010.service;

import com.example.hnk24cntt4_hoangthaiminh_010.model.entity.Post;

import java.util.List;

public interface PostService {
    Post addPost(Post post);
    List<Post> getPosts();
    Post putPost(Post post, Long id);
    Post patchPost(Post post, Long id);
    boolean deletePost(Long id);
    Post findPostById(Long id);
}
