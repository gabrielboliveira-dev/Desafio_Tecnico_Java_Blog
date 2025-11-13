package br.com.blog.application.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CommentCreateDTO {

    @NotBlank(message = "O autor é obrigatório")
    private String author;

    @NotBlank(message = "O conteúdo é obrigatório")
    private String content;
}