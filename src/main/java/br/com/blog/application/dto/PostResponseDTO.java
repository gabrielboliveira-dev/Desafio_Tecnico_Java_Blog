package br.com.blog.application.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
public class PostResponseDTO {
    private UUID id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private List<CommentResponseDTO> comments;
}