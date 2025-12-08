package com.example.tripus.tripus.repository;

import com.example.tripus.tripus.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}