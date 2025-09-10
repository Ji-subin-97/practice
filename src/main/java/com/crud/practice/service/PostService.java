package com.crud.practice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.crud.practice.dto.PostRequestDTO;
import com.crud.practice.dto.PostResponseDTO;
import com.crud.practice.entity.Post;
import com.crud.practice.repository.PostRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    @Transactional
    public Long createPost(PostRequestDTO requestDTO, UserDetails userDetails) {
        // Post post = requestDTO.toEntity();
        Post post = Post.builder()
                .title(requestDTO.title())
                .content(requestDTO.content())
                .author(userDetails.getUsername())
                .build();

        Post savedPost = postRepository.save(post);

        return savedPost.getId();
    }

    @Transactional
    public List<PostResponseDTO> getAllPosts() {
        return postRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(PostResponseDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public PostResponseDTO getPostById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시글을 찾을 수 없습니다. : " + id));
        return new PostResponseDTO(post);
    }

    @Transactional
    public Long updatePost(Long id, PostRequestDTO requestDTO, UserDetails userDetails) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시글을 찾을 수 없습니다. : " + id));

        if(!post.getAuthor().equals(userDetails.getUsername())) {
            throw new IllegalArgumentException("게시글 수정 권한이 없습니다.");
        }

        post.update(requestDTO.title(), requestDTO.content());
        return id;
    }

    @Transactional
    public void deletePost(Long id, UserDetails userDetails) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시글을 찾을 수 없습니다. : " + id));

        if(!post.getAuthor().equals(userDetails.getUsername())) {
            throw new IllegalArgumentException("게시글 수정 권한이 없습니다.");
        }

        postRepository.delete(post);
    }

}
