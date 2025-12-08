package com.example.tripus.tripus.service;

import com.example.tripus.tripus.entity.Board;
import com.example.tripus.tripus.entity.Comment;
import com.example.tripus.tripus.entity.Member;
import com.example.tripus.tripus.repository.BoardRepository;
import com.example.tripus.tripus.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardRepository boardRepository;
    private final CommentRepository commentRepository;

    // 글 작성
    @Transactional
    public void write(Board board, Member member) {
        board.setMember(member);
        board.setWriter(member.getNickname());
        board.setLikes(0);
        board.setViewCount(0);
        boardRepository.save(board);
    }

    // 목록 조회 (검색/전체)
    public List<Board> boardList(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return boardRepository.findByTitleContainingOrContentContaining(keyword, keyword);
        }
        return boardRepository.findAll();
    }

    // 카테고리별 조회
    public List<Board> boardListByCategory(String category) {
        return boardRepository.findByCategory(category);
    }

    // 내 글 조회
    public List<Board> boardListByMember(Member member) {
        return boardRepository.findByMember(member);
    }

    // 상세 보기
    @Transactional
    public Board boardView(Long id) {
        return boardRepository.findById(id).orElse(null);
    }

    // 조회수 증가
    @Transactional
    public void increaseViewCount(Long id) {
        Optional<Board> board = boardRepository.findById(id);
        board.ifPresent(b -> b.setViewCount(b.getViewCount() + 1));
    }

    // 삭제
    @Transactional
    public void delete(Long id) {
        boardRepository.deleteById(id);
    }

    // 수정
    @Transactional
    public void update(Long id, Board newBoard) {
        Board board = boardRepository.findById(id).orElse(null);
        if (board != null) {
            board.setTitle(newBoard.getTitle());
            board.setContent(newBoard.getContent());
            board.setCategory(newBoard.getCategory());
        }
    }

    // 댓글 작성
    @Transactional
    public void writeComment(Long boardId, String content, Member member) {
        Board board = boardRepository.findById(boardId).orElse(null);
        if (board != null) {
            Comment comment = new Comment();
            comment.setContent(content);
            comment.setWriter(member.getNickname());
            comment.setBoard(board);
            commentRepository.save(comment);
        }
    }

    // 좋아요 토글
    @Transactional
    public void toggleLike(Long boardId, Member member) {
        Board board = boardRepository.findById(boardId).orElse(null);
        if (board != null) {
            if (board.getLikedMembers().contains(member)) {
                board.getLikedMembers().remove(member);
                board.setLikes(board.getLikes() - 1);
            } else {
                board.getLikedMembers().add(member);
                board.setLikes(board.getLikes() + 1);
            }
        }
    }
}