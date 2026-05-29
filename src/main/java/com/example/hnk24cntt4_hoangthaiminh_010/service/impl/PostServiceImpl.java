package com.example.hnk24cntt4_hoangthaiminh_010.service.impl;

import com.example.hnk24cntt4_hoangthaiminh_010.model.entity.Post;
import com.example.hnk24cntt4_hoangthaiminh_010.repository.PostRepository;
import com.example.hnk24cntt4_hoangthaiminh_010.service.PostService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;

    @Override
    public Post addPost(Post post) {
        log.info("Adding post: {}", post);
        return postRepository.save(post);
    }

    @Override
    public List<Post> getPosts() {
        log.info("Getting {} posts", postRepository.findAll().size());
        return postRepository.findAll();
    }

    @Override
    public Post putPost(Post post, Long id) {
        log.info("Updating post: {}", post);
        if (postRepository.existsById(id)) {
            return postRepository.save(post);
        }
        log.error("Post with id {} does not exist", id);
        return null;
    }

    @Override
    public Post patchPost(Post post, Long id) {
        Post existingPost = postRepository.findById(id).get();
        if (existingPost != null) {
            log.info("Updating post: {}", post);
            if (existingPost.getUsername() != null) post.setUsername(existingPost.getUsername());
            if (existingPost.getContent() != null) post.setContent(existingPost.getContent());
            if (existingPost.getLikes() != null) post.setLikes(existingPost.getLikes());
            if (existingPost.getStatus() !=  null) post.setStatus(existingPost.getStatus());
            return postRepository.save(post);
        }
        log.error("Post with id {} does not exist", id);
        return null;
    }

    @Override
    public boolean deletePost(Long id) {
        if (postRepository.existsById(id)) {
            log.info("Deleting post: {}", id);
            postRepository.deleteById(id);
            return true;
        }
        log.error("Post with id {} does not exist", id);
        return false;
    }

    @Override
    public Post findPostById(Long id) {
        return postRepository.findById(id).orElse(null);
    }
}
