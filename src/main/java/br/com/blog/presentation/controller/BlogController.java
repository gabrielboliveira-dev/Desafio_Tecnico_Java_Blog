package br.com.blog.presentation.controller;

import br.com.blog.application.dto.*;
import br.com.blog.application.service.BlogServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class BlogController {

    private final BlogServiceImpl blogService;

    @PostMapping
    public ResponseEntity<PostResponseDTO> createPost(@Valid @RequestBody PostCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(blogService.createPost(dto));
    }

    @GetMapping
    public ResponseEntity<List<PostResponseDTO>> findAllPosts() {
        return ResponseEntity.ok(blogService.findAllPosts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostResponseDTO> findPostById(@PathVariable UUID id) {
        return ResponseEntity.ok(blogService.findPostById(id));
    }

    @PostMapping("/{postId}/comments")
    public ResponseEntity<CommentResponseDTO> addComment(
            @PathVariable UUID postId,
            @Valid @RequestBody CommentCreateDTO dto) {

        CommentResponseDTO response = blogService.addComment(postId, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}