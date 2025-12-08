package com.example.tripus.tripus.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Data
public class plan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String areaName;   // 지역명
    private String themeName;  // 테마명
    private String startDate;  // 시작일
    private String endDate;    // 종료일
    private String people;     // 인원수

    // ★ 검색 결과(HTML)를 통째로 저장 (용량이 크므로 LONGTEXT)
    @Column(columnDefinition = "LONGTEXT")
    private String content;

    @CreationTimestamp
    private LocalDateTime createdDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;
}