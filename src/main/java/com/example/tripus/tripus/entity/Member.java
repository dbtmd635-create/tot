package com.example.tripus.tripus.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "member")
public class Member {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email; // 아이디

    @Column(nullable = false)
    private String password;

    private String name;
    private String nickname;
    private LocalDate birth; // HTML date 타입 대응

    @CreationTimestamp
    private LocalDateTime joinDate;
}