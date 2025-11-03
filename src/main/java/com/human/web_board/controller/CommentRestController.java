package com.human.web_board.controller;

import com.human.web_board.dto.CommentCreateReq;
import com.human.web_board.dto.CommentRes;
import com.human.web_board.service.CommentService;
import com.human.web_board.service.PostService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
@Slf4j

public class CommentRestController {
    private final CommentService commentService;

    @PostMapping    // 댓글 등록
    public ResponseEntity<Long> create(@RequestBody CommentCreateReq req) {
        return ResponseEntity.ok(commentService.write(req));
    }

    @GetMapping("/{postId}")     // 댓글 목록 조회
    public ResponseEntity<List<CommentRes>> list(@PathVariable Long postId) {
        return ResponseEntity.ok(commentService.list(postId));
    }

    @PutMapping("/{id}")     // 댓글 수정
    public ResponseEntity<Boolean> edit(@PathVariable Long id, @RequestBody CommentCreateReq req) {
        return ResponseEntity.ok(commentService.edit(id, req));
    }

    @DeleteMapping("/{id}")  // 댓글 삭제
    public ResponseEntity<Boolean> delete(@PathVariable Long id) {
        return ResponseEntity.ok(commentService.delete(id));
    }
}
