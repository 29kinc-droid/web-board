package com.human.web_board.dao;

import com.human.web_board.dto.CommentCreateReq;
import com.human.web_board.dto.CommentRes;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.intellij.lang.annotations.Language;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
@RequiredArgsConstructor
@Slf4j
public class CommentDao {
    private final JdbcTemplate jdbc;

    // 댓글 등록
    public Long save(CommentCreateReq req) {
        @Language("SQL")
        String sql = "INSERT INTO comments(id, post_id, member_id, content)" +
                "VALUES(seq_comments.NEXTVAL, ?, ?, ?)";
        jdbc.update(sql, req.getPostId(), req.getMemberId(), req.getContent());
        return jdbc.queryForObject("SELECT seq_comments.CURRVAL FROM dual", long.class);
    }
    // 댓글 가져오기 (게시글 ID를 통해서 가져와야 함)
    public List<CommentRes> findByPostId(Long postId) {
        @Language("SQL")
        String sql = """
                SELECT c.id, p.id as post_id, m.id as member_id, m.email as member_email, c.content, c.created_at
                FROM comments c
                JOIN member m ON c.member_id = m.id
                JOIN post p ON c.post_id = p.id
                WHERE p.id = ?
                ORDER BY c.id ASC
            """;
        return jdbc.query(sql, new CommentResRowMapper(), postId);
    }

    // 댓글 삭제
    public boolean delete(Long id) {
        @Language("SQL")
        String sql = "DELETE FROM comments WHERE id = ?";
        return jdbc.update(sql, id) > 0;
    }

    // 댓글 수정
    public boolean update(Long id, CommentCreateReq req) {
        @Language("SQL")
        String sql = "UPDATE comments SET post_id = ?, member_id = ?, content = ? WHERE id = ?";
        return jdbc.update(sql, req.getPostId(), req.getMemberId(), req.getContent(), id) > 0;
    }

    // mapper 메서드

    static class CommentResRowMapper implements RowMapper<CommentRes> {

        @Override
        public CommentRes mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new CommentRes(
                    rs.getLong("id"),
                    rs.getLong("post_id"),
                    rs.getLong("member_id"),
                    rs.getString("member_email"),
                    rs.getString("content"),
                    rs.getTimestamp("created_at").toLocalDateTime()
            );
        }
    }
}
