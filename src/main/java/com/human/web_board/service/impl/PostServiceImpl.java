package com.human.web_board.service.impl;

import com.human.web_board.dao.MemberDao;
import com.human.web_board.dao.PostDao;
import com.human.web_board.dto.PostCreateReq;
import com.human.web_board.dto.PostRes;
import com.human.web_board.service.PostService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostDao postDao;
    private final MemberDao memberDao;

    @Override
    @Transactional
    public Long write(PostCreateReq req) {
        if (memberDao.findById(req.getMemberId()) == null)
            throw new IllegalArgumentException("존재하지 않는 회원입니다");
        return postDao.save(req);
    }

    @Override
    public List<PostRes> list() {
        return postDao.findAll();
    }

    @Override
    public PostRes get(Long id) {
        PostRes postRes = postDao.findById(id);
        if (postRes == null) throw new IllegalArgumentException("존재하지 않는 게시물입니다");
        return postRes;
    }

    @Override
    @Transactional
    public boolean edit(Long id, PostCreateReq req) {
        if (postDao.findById(id) == null)
            throw new IllegalArgumentException("존재하지 않는 게시물입니다");
        if (memberDao.findById(req.getMemberId()) == null)
            throw new IllegalArgumentException("존재하지 않는 회원입니다");
        return postDao.update(id, req);
    }

    @Override
    @Transactional
    public boolean delete(Long id) {
        if (!postDao.delete(id)) {
            throw new IllegalArgumentException("존재하지 않는 게시물입니다");
        }
        return true;
    }
}
