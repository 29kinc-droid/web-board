package com.human.web_board.service;

import com.human.web_board.dao.*;
import com.human.web_board.dto.CommentCreateReq;
import com.human.web_board.dto.PostCreateReq;
import com.human.web_board.dto.PostRes;
import com.human.web_board.model.Member;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
@AllArgsConstructor
public class Service implements CommandLineRunner {
    private static final Scanner sc = new Scanner(System.in);
    private final MemberDao memberDao;
    private final PostDao postDao;
    private final CommentDao commentDao;

    @Override
    public void run(String... args) throws Exception{

        while (true) {

            int category = 0, subCategory = 0;

            System.out.println("대상선택");
            System.out.println("[1]멤버");
            System.out.println("[2]게시글");
            System.out.println("[3]댓글");
            System.out.println("[4]종료");

            switch (sc.nextInt()) {
                case 1: category = 1; break;
                case 2: category = 2; break;
                case 3: category = 3; break;
                case 4: System.exit(0);
            }

            System.out.println("작업선택");
            System.out.println("[1]전체조회");
            System.out.println("[2]조회");
            System.out.println("[3]생성");
            System.out.println("[4]수정");
            System.out.println("[5]삭제");
            System.out.println("[6]처음으로");

            switch (sc.nextInt()) {
                case 1: subCategory = 1; break;
                case 2: subCategory = 2; break;
                case 3: subCategory = 3; break;
                case 4: subCategory = 4; break;
                case 5: subCategory = 5; break;
                case 6: continue;
            }

            switch (category) {
                case 1:
                    switch (subCategory) {
                        case 1:
                            for (Member e : memberDao.findAll()) System.out.println(e);
                            break;
                        case 2: memberDao.findById(sc.nextLong()); break;
                        case 3: memberDao.save(new Member(
                                (long)0,
                                sc.next(),
                                sc.next(),
                                sc.next(),
                                null
                        )); break;
                        case 4: break;
                        case 5: break;
                    };
                    break;

                case 2:
                    switch (subCategory) {
                        case 1:
                            for (PostRes e : postDao.findAll()) System.out.println(e);
                            break;
                        case 2: postDao.findById(sc.nextLong()); break;
                        case 3: postDao.save(new PostCreateReq(
                                sc.next(),
                                sc.next(),
                                sc.next()
                        )); break;
                        case 4: postDao.update(sc.nextLong(), new PostCreateReq(
                                sc.next(),
                                sc.next(),
                                sc.next()
                        )); break;
                        case 5: postDao.delete(sc.nextLong()); break;
                    };
                    break;
                case 3:

                    switch (subCategory) {
                        case 1: break;
                        case 2: System.out.println(commentDao.findById(sc.nextLong())); break;
                        case 3: commentDao.save(new CommentCreateReq(
                                sc.nextLong(),
                                sc.nextLong(),
                                sc.next()
                        )); break;
                        case 4: commentDao.update(sc.nextLong(), new CommentCreateReq(
                                sc.nextLong(),
                                sc.nextLong(),
                                sc.next()
                        )); break;
                        case 5: commentDao.delete(sc.nextLong()); break;
                    };
                    break;
            }
        }
    }
}
