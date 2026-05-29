package com.example.hnk24cntt4_hoangthaiminh_010.controller;

import com.example.hnk24cntt4_hoangthaiminh_010.model.dto.response.ApiDataResponse;
import com.example.hnk24cntt4_hoangthaiminh_010.model.entity.Post;
import com.example.hnk24cntt4_hoangthaiminh_010.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/post")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @PostMapping
    public ResponseEntity<ApiDataResponse<Post>> addPost(@RequestBody Post post) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm bài viết thành công",
                postService.addPost(post),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Post>>> getAllPosts() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách bài viết thành công",
                postService.getPosts(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Post>> updatePost(@PathVariable Long id, @RequestBody Post post) {
        if (postService.findPostById(id) == null) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "Không tìm thấy bài viết có id = "+ id,
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Sửa thành công bài viết có id ="+id,
                postService.putPost(post, id),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Post>> patchPost(@PathVariable Long id, @RequestBody Post post) {
        if (postService.findPostById(id) == null) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "Không tìm thấy bài viết có id = "+ id,
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Sửa thành công bài viết có id ="+id,
                postService.patchPost(post, id),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Boolean>> deletePost(@PathVariable Long id) {
        if (postService.findPostById(id) == null) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "Không tìm thấy bài viết có id = "+ id,
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Xóa thành công bài viết có id ="+id,
                postService.deletePost(id),
                HttpStatus.NO_CONTENT
        ), HttpStatus.NO_CONTENT);
    }
}
