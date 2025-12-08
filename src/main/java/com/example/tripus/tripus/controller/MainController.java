package com.example.tripus.tripus.controller;

import com.example.tripus.tripus.entity.Board;
import com.example.tripus.tripus.entity.Member;
import com.example.tripus.tripus.entity.plan;
import com.example.tripus.tripus.service.BoardService;
import com.example.tripus.tripus.service.PlanService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;
import java.util.List;

@Controller
public class MainController {

    @Autowired private RestTemplate restTemplate;
    @Autowired private BoardService boardService;
    @Autowired private PlanService planService;

    @GetMapping("/") public String index() { return "index"; }
    @GetMapping("/login") public String login() { return "login"; }
    @GetMapping("/register") public String register() { return "register"; }
    @GetMapping("/find_id") public String findId() { return "find_id"; }
    @GetMapping("/find_pw") public String findPw() { return "find_pw"; }
    @GetMapping("/map") public String map() { return "map"; }
    @GetMapping("/Trip") public String Trip() { return "Trip"; }
    @GetMapping("/weather") public String weather() { return "weather"; }

    // 일정 페이지 (수정/신규)
    @GetMapping("/plans")
    public String plans(@RequestParam(value = "id", required = false) Long id, Model model) {
        if (id != null) {
            plan plan = planService.getPlan(id);
            model.addAttribute("plan", plan);
        }
        return "plans";
    }

    // 일정 저장 API
    @PostMapping("/api/plan/save")
    @ResponseBody
    public String savePlanAPI(@RequestParam(value = "id", required = false) Long id,
                              @RequestParam("area") String area, @RequestParam("theme") String theme,
                              @RequestParam("startDate") String startDate, @RequestParam("endDate") String endDate,
                              @RequestParam("people") String people, @RequestParam("content") String content,
                              HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loginUser") == null) return "FAIL";
        Member loginUser = (Member) session.getAttribute("loginUser");
        planService.savePlan(id, loginUser, area, theme, startDate, endDate, people, content);
        return "SUCCESS";
    }

    // 일정 삭제 API
    @PostMapping("/api/plan/delete")
    @ResponseBody
    public String deletePlanAPI(@RequestParam("id") Long id) {
        planService.deletePlan(id);
        return "SUCCESS";
    }

    // 마이페이지
    @GetMapping("/mypage")
    public String myPage(HttpServletRequest request, Model model) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loginUser") == null) return "redirect:/login";
        Member loginUser = (Member) session.getAttribute("loginUser");
        model.addAttribute("user", loginUser);
        model.addAttribute("myBoards", boardService.boardListByMember(loginUser));
        model.addAttribute("myPlans", planService.getMyPlans(loginUser));
        return "mypage";
    }

    // ★★★ [수정됨] 게시글 목록 (카테고리 필터링 기능 추가됨) ★★★
    @GetMapping("/board/list")
    public String boardList(Model model,
                            @RequestParam(value="keyword", required = false) String keyword,
                            @RequestParam(value="category", required = false) String category) {

        List<Board> list;

        // 1. 카테고리 버튼을 눌렀을 때 (자유, 질문, 후기)
        if (category != null && !category.isEmpty()) {
            list = boardService.boardListByCategory(category);
        }
        // 2. 검색어를 입력했을 때
        else if (keyword != null && !keyword.isEmpty()) {
            list = boardService.boardList(keyword);
        }
        // 3. 전체 목록
        else {
            list = boardService.boardList(null);
        }

        model.addAttribute("list", list);
        return "boardList";
    }

    // --- 게시판 글쓰기, 상세, 수정, 삭제 등 (기존 유지) ---
    @GetMapping("/board/write") public String boardWrite(HttpServletRequest r){ return (r.getSession(false)!=null && r.getSession(false).getAttribute("loginUser")!=null)?"boardWrite":"redirect:/login"; }
    @PostMapping("/board/save") public String boardSave(@ModelAttribute Board b, HttpServletRequest r){ Member m=(Member)r.getSession().getAttribute("loginUser"); if(m!=null) boardService.write(b,m); return "redirect:/board/list"; }
    @GetMapping("/board/view/{id}") public String boardView(@PathVariable Long id, Model m, @RequestParam(value="fromLike",required=false) Boolean fl){ if(fl==null||!fl)boardService.increaseViewCount(id); m.addAttribute("board",boardService.boardView(id)); return "boardDetail"; }
    @GetMapping("/board/edit/{id}") public String boardEdit(@PathVariable Long id, Model m){ m.addAttribute("board",boardService.boardView(id)); return "boardEdit"; }
    @PostMapping("/board/update/{id}") public String boardUpdate(@PathVariable Long id, @ModelAttribute Board b){ boardService.update(id,b); return "redirect:/board/view/"+id; }
    @GetMapping("/board/delete/{id}") public String boardDelete(@PathVariable Long id){ boardService.delete(id); return "redirect:/board/list"; }
    @GetMapping("/board/like/{id}") public String boardLike(@PathVariable Long id, HttpServletRequest r){ Member m=(Member)r.getSession().getAttribute("loginUser"); if(m==null)return "redirect:/login"; boardService.toggleLike(id,m); return "redirect:/board/view/"+id+"?fromLike=true"; }
    @PostMapping("/board/comment/{id}") public String boardComment(@PathVariable Long id, @RequestParam("commentContent")String c, HttpServletRequest r){ Member m=(Member)r.getSession().getAttribute("loginUser"); if(m==null)return "redirect:/login"; boardService.writeComment(id,c,m); return "redirect:/board/view/"+id+"?fromLike=true"; }

    // 날씨 API
    @GetMapping("/api/weather") @ResponseBody public String weather(@RequestParam("base_date")String d,@RequestParam("base_time")String t,@RequestParam("nx")String x,@RequestParam("ny")String y){
        try{
            return restTemplate.getForObject(UriComponentsBuilder.fromHttpUrl("http://apis.data.go.kr/1360000/VilageFcstInfoService_2.0/getUltraSrtNcst")
                    // 🔑 키 명칭: serviceKey (공공데이터포털 기상청 단기예보 서비스)
                    // 🚨 [필수 수정 사항] 여기에 본인의 API 키를 입력해 주세요. (예: afe130b4c...)
                    .queryParam("serviceKey","[여기에 API 키를 입력해 주세요]")
                    .queryParam("pageNo","1").queryParam("numOfRows","100").queryParam("dataType","JSON").queryParam("base_date",d).queryParam("base_time",t).queryParam("nx",x).queryParam("ny",y)
                    .build(true).toUri(),String.class);
        }catch(Exception e){
            return "{\"response\":{\"header\":{\"resultCode\":\"99\"}}}";
        }
    }
}