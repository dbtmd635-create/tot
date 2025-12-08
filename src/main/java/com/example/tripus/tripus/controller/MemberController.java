package com.example.tripus.tripus.controller;

import com.example.tripus.tripus.entity.Member;
import com.example.tripus.tripus.service.MemberService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    // 회원가입 (가입 후 바로 로그인 처리)
    @PostMapping("/register")
    public String register(@ModelAttribute Member member, HttpServletRequest request) {
        memberService.join(member);

        // 세션에 로그인 정보 저장 (자동 로그인)
        HttpSession session = request.getSession();
        session.setAttribute("loginUser", member);

        return "redirect:/";
    }

    // 로그인
    @PostMapping("/login")
    public String login(@RequestParam("email") String email,
                        @RequestParam("password") String password,
                        HttpServletRequest request) {
        Member loginMember = memberService.login(email, password);

        if (loginMember == null) {
            return "redirect:/login?error";
        }

        // 로그인 성공 -> 세션 저장 (마이페이지 뜨게 함)
        HttpSession session = request.getSession();
        session.setAttribute("loginUser", loginMember);

        return "redirect:/";
    }

    // 로그아웃
    @GetMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/";
    }

    // 아이디 찾기 (Alert 창 띄우기)
    @PostMapping("/find_id")
    public void findId(@RequestParam("nameinput") String name,
                       @RequestParam("dateinput") LocalDate birth,
                       HttpServletResponse response) throws IOException {
        String foundId = memberService.findId(name, birth);

        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        if (foundId != null) {
            out.println("<script>alert('회원님의 아이디는 [" + foundId + "] 입니다.'); location.href='/login';</script>");
        } else {
            out.println("<script>alert('일치하는 회원 정보가 없습니다.'); history.back();</script>");
        }
        out.flush();
    }

    // 비밀번호 찾기 (Alert 창 띄우기)
    @PostMapping("/find_pw")
    public void findPw(@RequestParam("idinput") String email,
                       @RequestParam("nameinput") String name,
                       @RequestParam("dateinput") LocalDate birth,
                       HttpServletResponse response) throws IOException {
        String foundPw = memberService.findPw(email, name, birth);

        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        if (foundPw != null) {
            out.println("<script>alert('회원님의 비밀번호는 [" + foundPw + "] 입니다.'); location.href='/login';</script>");
        } else {
            out.println("<script>alert('일치하는 회원 정보가 없습니다.'); history.back();</script>");
        }
        out.flush();
    }
}