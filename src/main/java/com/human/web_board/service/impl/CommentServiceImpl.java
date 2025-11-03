package com.human.web_board.service.impl;

import com.human.web_board.dao.CommentDao;
import com.human.web_board.dao.MemberDao;
import com.human.web_board.dao.PostDao;
import com.human.web_board.dto.CommentCreateReq;
import com.human.web_board.dto.CommentRes;
import com.human.web_board.service.CommentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CommentServiceImpl implements CommentService {
    private final CommentDao commentDao;
    private final MemberDao memberDao;
    private final PostDao postDao;

    @Override
    @Transactional
    public Long write(CommentCreateReq req) {
        if (memberDao.findById(req.getMemberId()) == null)
            throw new IllegalArgumentException("존재하지 않는 회원입니다");
        if (postDao.findById(req.getPostId()) == null)
            throw new IllegalArgumentException("존재하지 않는 게시물입니다");
        return commentDao.save(req);
    }

    @Override
    @Transactional
    public List<CommentRes> list(Long postId) {
        if (postDao.findById(postId) == null)
            throw new IllegalArgumentException("존재하지 않는 게시물입니다");

        return commentDao.findByPostId(postId);
    }

    @Override
    @Transactional
    public boolean edit(Long id, CommentCreateReq req) {
        if (memberDao.findById(req.getMemberId()) == null)
            throw new IllegalArgumentException("존재하지 않는 회원입니다");
        if (postDao.findById(req.getPostId()) == null)
            throw new IllegalArgumentException("존재하지 않는 게시물입니다");
        if (!commentDao.update(id, req)) {
            throw new IllegalArgumentException("댓글을 수정할 수 없습니다");
        }
        return true;
    }

    @Override
    public boolean delete(Long id) {
        if (!commentDao.delete(id)) {
            throw new IllegalArgumentException("댓글을 삭제할 수 없습니다");
        }
        return true;
    }
}
