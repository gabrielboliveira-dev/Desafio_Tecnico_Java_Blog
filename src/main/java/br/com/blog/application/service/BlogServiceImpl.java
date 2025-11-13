package br.com.blog.application.service;

import br.com.blog.application.dto.*;
import br.com.blog.application.exception.ResourceNotFoundException;
import br.com.blog.domain.entity.Comment;
import br.com.blog.domain.entity.Post;
import br.com.blog.domain.repository.CommentRepository;
import br.com.blog.domain.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BlogServiceImpl {

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;

    @Transactional
    public PostResponseDTO createPost(PostCreateDTO dto) {
        Post post = new Post();
        post.setTitle(dto.getTitle());
        post.setContent(dto.getContent());

        Post saved = postRepository.save(post);
        return mapPostToDTO(saved);
    }

    @Transactional(readOnly = true)
    public List<PostResponseDTO> findAllPosts() {
        return postRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt")).stream()
                .map(this::mapPostToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PostResponseDTO findPostById(UUID id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post não encontrado"));
        return mapPostToDTO(post);
    }

    @Transactional
    public CommentResponseDTO addComment(UUID postId, CommentCreateDTO dto) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post não encontrado ao adicionar comentário"));

        Comment comment = new Comment();
        comment.setAuthor(dto.getAuthor());
        comment.setContent(dto.getContent());

        comment.setPost(post);

        Comment saved = commentRepository.save(comment);
        return mapCommentToDTO(saved);
    }

    private PostResponseDTO mapPostToDTO(Post post) {
        PostResponseDTO dto = new PostResponseDTO();
        dto.setId(post.getId());
        dto.setTitle(post.getTitle());
        dto.setContent(post.getContent());
        dto.setCreatedAt(post.getCreatedAt());

        if (post.getComments() != null) {
            dto.setComments(post.getComments().stream()
                    .map(this::mapCommentToDTO)
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    private CommentResponseDTO mapCommentToDTO(Comment comment) {
        CommentResponseDTO dto = new CommentResponseDTO();
        dto.setId(comment.getId());
        dto.setAuthor(comment.getAuthor());
        dto.setContent(comment.getContent());
        dto.setCreatedAt(comment.getCreatedAt());
        return dto;
    }
}