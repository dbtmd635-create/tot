package com.example.tripus.tripus.repository;

import com.example.tripus.tripus.entity.Board;
import com.example.tripus.tripus.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BoardRepository extends JpaRepository<Board, Long> {

    // 카테고리별 조회
    List<Board> findByCategory(String category);

    // 검색 기능
    List<Board> findByTitleContainingOrContentContaining(String title, String content);

    // ★ 이게 없으면 에러납니다! (내 글 보기 기능)
    List<Board> findByMember(Member member);
}