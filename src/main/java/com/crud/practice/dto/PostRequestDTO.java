package com.crud.practice.dto;

import com.crud.practice.entity.Post;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PostRequestDTO(
    @NotBlank(message = "제목은 필수 입력 값입니다.")
    @Size(max = 100, message = "제목은 100자를 초과할 수 없습니다.")
    String title, 

    @NotBlank(message = "내용은 필수 입력 값입니다.")
    String content, 

    @NotBlank(message = "작성자는 필수 입력 값입니다.")
    @Size(max = 50, message = "작성자는 50자를 초과할 수 없습니다.")
    String author) {
    
    public Post toEntity() {
        return Post.builder()
                .title(this.title)
                .content(this.content)
                .author(this.author)
                .build();
    }
    
}
