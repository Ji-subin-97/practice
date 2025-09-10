package com.crud.practice.dto;

import java.time.LocalDateTime;

import com.crud.practice.entity.Post;

public record PostResponseDTO(
    Long id,
    String title,
    String content,
    String author,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    
    public PostResponseDTO(Post post) {
        this(
            post.getId(),
            post.getTitle(),
            post.getContent(),
            post.getAuthor(),
            post.getCreatedAt(),
            post.getUpdatedAt()
        );
    }

}
