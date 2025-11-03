package com.human.web_board.service;

import com.human.web_board.dto.*;

import java.util.List;

public interface CommentService {
    Long write(CommentCreateReq req);

    List<CommentRes> list(Long postId);

    boolean edit(Long id, CommentCreateReq req);

    boolean delete(Long id);
}
