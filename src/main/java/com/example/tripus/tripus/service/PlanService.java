package com.example.tripus.tripus.service;

import com.example.tripus.tripus.entity.Member;
import com.example.tripus.tripus.entity.plan;
import com.example.tripus.tripus.repository.PlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PlanService {

    private final PlanRepository planRepository;

    // ★ [핵심] ID가 있으면 수정(Update), 없으면 신규생성(Insert)
    @Transactional
    public void savePlan(Long id, Member member, String area, String theme, String start, String end, String people, String content) {
        plan plan;
        if (id != null) {
            // 수정: 기존 데이터 가져오기
            plan = planRepository.findById(id).orElse(new plan());
        } else {
            // 신규: 새 객체 생성
            plan = new plan();
            plan.setMember(member);
        }
        // 내용 업데이트 (공통)
        plan.setAreaName(area);
        plan.setThemeName(theme);
        plan.setStartDate(start);
        plan.setEndDate(end);
        plan.setPeople(people);
        plan.setContent(content);

        planRepository.save(plan);
    }

    // 내 목록 가져오기
    public List<plan> getMyPlans(Member member) {
        return planRepository.findByMemberOrderByCreatedDateDesc(member);
    }

    // ★ [추가] 수정용 단건 조회
    public plan getPlan(Long id) {
        return planRepository.findById(id).orElse(null);
    }

    @Transactional
    public void deletePlan(Long id) {
        planRepository.deleteById(id);
    }
}