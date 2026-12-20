package com.example.boot_practice.post.service;

import com.example.boot_practice.post.entity.Post;
import com.example.boot_practice.post.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PostService {
    @Autowired
    private PostRepository postRepository;

    public Optional<Post> findByPostId(Long id) {
        return postRepository.findByPostId(id);
    }
}
