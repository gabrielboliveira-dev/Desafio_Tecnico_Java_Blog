# Desafio Técnico: Sistema de Blog (API REST)

## Contexto

Este projeto é uma API RESTful para um sistema de blog simples. O objetivo é gerenciar postagens e seus respectivos comentários, focando na modelagem de relacionamento **Um-para-Muitos** (One-to-Many) e na exposição de recursos aninhados.

## 🚀 Requisitos Funcionais

1.  **Posts:**
    * Criar um novo post (Título, Conteúdo).
    * Listar todos os posts (Data de criação decrescente).
    * Buscar um post específico por ID (trazendo seus comentários).
2.  **Comentários:**
    * Adicionar um comentário a um post existente.
    * Um comentário deve ter: Autor e Conteúdo.

## 🛠️ Tecnologias Utilizadas

* **Java 17**
* **Spring Boot 3**
* **Spring Data JPA**
* **H2 Database**
* **Lombok**
* **Bean Validation**

## 🎯 Objetivos de Aprendizado (Clean Code & SOLID)

* **Relacionamento JPA (@OneToMany):** Modelagem bidirecional entre Post e Comentário.
* **Nested Resources (Recursos Aninhados):** Design de URL RESTful (`POST /posts/{id}/comments`).
* **DTOs de Resposta:** Como estruturar o JSON para que, ao buscar um Post, os comentários venham aninhados corretamente.
* **Timestamps:** Uso de `@CreationTimestamp` para gerenciar datas automaticamente.

## Endpoints

| Método | URI | Descrição |
| :--- | :--- | :--- |
| `POST` | `/posts` | Cria um novo post. |
| `GET` | `/posts` | Lista todos os posts (resumo). |
| `GET` | `/posts/{id}` | Detalhes do post (inclui lista de comentários). |
| `POST` | `/posts/{postId}/comments` | Adiciona um comentário ao post específico. |
