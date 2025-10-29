package com.human.web_board.model;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Comment {
    private long id;
    private long postId;
    private long memberUd;
    private String content;
    private LocalDateTime createdAt;
}
