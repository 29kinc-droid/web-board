package com.human.web_board.controller;

import com.human.web_board.dto.MemberRes;
import com.human.web_board.dto.PostRes;
import com.human.web_board.service.MemberService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/members")
@Slf4j
public class MemberController {
    private final MemberService memberService;

    @GetMapping
    public String list(HttpSession session, Model model) {
        // 로그인 여부 확인
        var loginMember = session.getAttribute("loginMember");
        if (loginMember == null) return "redirect:/";   // 세션이 없으면 로그인 페이지로 이동
        List<MemberRes> list = memberService.list();
        model.addAttribute("members", list);
        model.addAttribute("active", "members");
        return "member/list";
    }

    @GetMapping("/new")
    public String signup() {
        return "member/signup";
    }
}
