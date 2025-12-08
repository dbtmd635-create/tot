package com.example.tripus.tripus.service;

import com.example.tripus.tripus.entity.Member;
import com.example.tripus.tripus.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;

    // 회원가입
    public void join(Member member) {
        memberRepository.save(member);
    }

    // 로그인
    public Member login(String email, String password) {
        Optional<Member> findMember = memberRepository.findByEmail(email);
        if (findMember.isPresent()) {
            Member member = findMember.get();
            if (member.getPassword().equals(password)) {
                return member;
            }
        }
        return null;
    }

    // 아이디 찾기 로직
    public String findId(String name, LocalDate birth) {
        Optional<Member> member = memberRepository. findByNameAndBirth(name, birth);
        // 찾으면 이메일(ID) 반환, 없으면 null
        return member.map(Member::getEmail).orElse(null);
    }

    // 비밀번호 찾기 로직
    public String findPw(String email, String name, LocalDate birth) {
        Optional<Member> member = memberRepository.findByEmailAndNameAndBirth(email, name, birth);
        // 찾으면 비밀번호 반환, 없으면 null
        return member.map(Member::getPassword).orElse(null);
    }
}