package com.example.boot_practice.post.response;

import com.example.boot_practice.post.entity.Post;

import java.time.LocalDateTime;

public record PostDTO(
        Long postId,
        Long authorId,
        String title,
        String content,
        Integer viewCount,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        LocalDateTime deletedAt
) {
    public static PostDTO from(Post post) {
        return new PostDTO(
            post.getPostId(),
            post.getAuthorId(),
            post.getTitle(),
            post.getContent(),
            post.getViewCount(),
            post.getCreatedAt(),
            post.getUpdatedAt(),
            post.getDeletedAt()
        );
    }
}
