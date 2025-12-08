package com.example.tripus.tripus.repository;

import com.example.tripus.tripus.entity.Member;
import com.example.tripus.tripus.entity.plan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlanRepository extends JpaRepository<plan, Long> {
    List<plan> findByMemberOrderByCreatedDateDesc(Member member);
}