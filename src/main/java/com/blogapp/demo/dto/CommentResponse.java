package com.blogapp.demo.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CommentResponse {
    private Long id;
    private String content;
    private LocalDateTime createdAt;
    private String username;  // who commented
    private Long postId;      // which post
}