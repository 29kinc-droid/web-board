package com.human.web_board.dao;

import com.human.web_board.dto.PostCreateReq;
import com.human.web_board.dto.PostRes;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
@RequiredArgsConstructor
@Slf4j
public class PostDao {
    private final JdbcTemplate jdbc;

    // 게시글 등록
    public Long save(PostCreateReq req) {
        String sql = "INSERT INTO post(id, member_id, title, content)" +
                "VALUES(seq_post.NEXTVAL, ?, ?, ?)";
        jdbc.update(sql, req.getMemberId(), req.getTitle(), req.getContent());
        return jdbc.queryForObject("SELECT seq_post.CURRVAL FROM dual", Long.class);
    }

    // 게시글 목록 보기
    public List<PostRes> findAll() {
        String sql = """
                SELECT p.id, p.member_id, m.email as member_email, p.title, p.content, p.created_at
                FROM post p JOIN member m ON p.member_id = m.id
                ORDER BY p.id DESC
                """;
        return jdbc.query(sql, new PostResRowMapper());
    }

    // id로 게시글 가져오기
    public PostRes findById(Long id) {
        String sql = "SELECT * FROM post WHERE id = ?";
        List<PostRes> list = jdbc.query(sql, new PostResRowMapper(), id);
        return list.isEmpty()? null : list.get(0);
    }

    // 게시글 수정
    public boolean update(Long id, PostCreateReq req) {
        String sql = "UPDATE post SET member_id = ?, title = ?, content = ? WHERE id = ?";
        jdbc.update(sql, req.getMemberId(), req.getTitle(), req.getContent(), id);
        return true;
    }

    // 게시글 삭제
    public boolean delete(Long id) {
        String sql = "DELETE FROM post WHERE id = ?";
        jdbc.update(sql, id);
        return true;
    }

    // mapper 메서드 생성
    static class PostResRowMapper implements RowMapper<PostRes> {

        @Override
        public PostRes mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new PostRes(
                    rs.getLong("id"),
                    rs.getLong("member_id"),
                    rs.getString("member_email"),
                    rs.getString("title"),
                    rs.getString("content"),
                    rs.getTimestamp("created_at").toLocalDateTime()
            );
        }
    }
}
