package com.human.web_board.model;

import lombok.*;

import java.sql.Clob;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Post {
    private long id;
    private long memberId;
    private String title;
    private Clob content;
    private LocalDateTime createdAt;
}
