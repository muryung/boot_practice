package com.example.boot_practice.post.controller;

import com.example.boot_practice.post.entity.Post;
import com.example.boot_practice.post.response.PostDTO;
import com.example.boot_practice.post.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@RestController
@RequestMapping("/posts")
public class PostController {
    @Autowired
    private PostService postService;

    @GetMapping("/{postId}")
    public ResponseEntity<PostDTO> getPost(@PathVariable Long postId) throws Exception {
        Optional<Post> post = postService.findByPostId(postId);

        if  (post.isPresent()) {
            PostDTO postDTO = PostDTO.from(post.get());
            return post
                    .map(tmp -> ResponseEntity.ok(postDTO))
                    .orElse(ResponseEntity.notFound().build());
        } else {
            throw new Exception("포스트를 찾을 수 없습니다.");
        }
     }
}
