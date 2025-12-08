    package com.example.tripus.tripus.repository;

    import com.example.tripus.tripus.entity.Member;
    import org.springframework.data.jpa.repository.JpaRepository;
    import java.time.LocalDate;
    import java.util.Optional;

    public interface MemberRepository extends JpaRepository<Member, Long> {
        // 로그인용 (이메일로 조회)
        Optional<Member> findByEmail(String email);

        // ★ 아이디 찾기용 (이름 + 생년월일로 조회) - 이 줄이 없어서 에러가 났던 겁니다.
        Optional<Member> findByNameAndBirth(String name, LocalDate birth);

        // ★ 비밀번호 찾기용 (이메일 + 이름 + 생년월일로 조회) - 이 줄도 꼭 있어야 합니다.
        Optional<Member> findByEmailAndNameAndBirth(String email, String name, LocalDate birth);
    }