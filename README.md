# 🎓 전주대학교 웹응용 프로젝트: ToT (Trip of Tour)

<div align="center">
  <img width="200" alt="로고" src="https://github.com/user-attachments/assets/e1fb407b-2e5f-4c82-95a2-7e861f5c609b" />
  <br>
  <h3>AI 기반 맞춤형 여행지 추천 & 일정 관리 플랫폼</h3>
</div>

<br>

**ToT(Trip of Tour)**는 **AI 기술과 공공 데이터를 결합**하여 사용자에게 최적의 여행 경로를 추천하고, 복잡한 여행 준비 과정을 3단계로 단순화하여 혁신적인 경험을 제공하는 **웹 애플리케이션**입니다.

---

## ✨ Features (주요 기능)

* **🗺️ AI 기반 맞춤형 일정 설계:** 출발지, 도착지, 테마를 선택하면 최적의 경로와 관광지를 AI가 추천합니다.
* **🤖 대화형 AI 챗봇:** OpenAI API를 연동하여 여행지에 대한 실시간 질문과 추천을 제공합니다.
* **🌦️ 실시간 정보 통합:** 기상청 및 카카오맵 API를 통해 여행지의 날씨와 위치 정보를 실시간으로 확인합니다.
* **🧩 지역별 테마 여행:** 전국 주요 도시의 인기 관광지를 테마별/지역별로 탐색할 수 있습니다.
* **🗣️ 커뮤니티 & 공유:** 사용자 간 여행 후기 및 팁을 공유하는 게시판 기능을 제공합니다.
* **📂 마이페이지 관리:** 내가 생성한 여행 일정을 저장, 조회, 수정, 삭제할 수 있습니다.

---

## 🛠️ Tools (기술 스택 및 개발 환경)

| 구분 | 주요 기술 | 상세 내용 |
| :--- | :--- | :--- |
| **Backend** | ![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat-square&logo=spring-boot&logoColor=white) | RESTful API 설계, 비즈니스 로직, AI 알고리즘 구현 |
| **Frontend** | ![HTML5](https://img.shields.io/badge/HTML5-E34F26?style=flat-square&logo=html5&logoColor=white) ![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=flat-square&logo=javascript&logoColor=black) | Thymeleaf 템플릿 엔진, 반응형 웹 디자인, 동적 UI 구현 |
| **Database** | ![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white) | 관계형 DB 설계, Workbench 활용, 데이터 모델링 및 쿼리 최적화 |
| **Infra** | ![Ubuntu](https://img.shields.io/badge/Ubuntu-E95420?style=flat-square&logo=ubuntu&logoColor=white) | Linux 서버 환경 구축 및 배포 |

---

## 🌐 API (주요 연동 서비스)

* **Kakao Maps API**: 여행지 위치 시각화, 장소 검색, 경로 마커 표시
* **Kakao Login API**: OAuth 2.0 기반 간편 로그인/회원가입
* **OpenAI API (ChatGPT)**: 여행 관련 질의응답 및 맞춤형 가이드 제공
* **한국관광공사 Tour API**: 국내 지역별 관광지 데이터 및 상세 정보 조회
* **기상청 날씨 API**: 여행지 실시간 기상 정보 연동

---

## 🗄️ Database Schema (ERD)

프로젝트의 데이터베이스 설계 구조입니다. 회원, 게시판, 댓글, 여행 계획 간의 관계를 정의하였습니다.

<img width="100%" alt="데이터베이스" src="https://github.com/user-attachments/assets/d36e5209-eeee-4bf5-9e8c-2604c7482ea6" />

---

## 💻 DEMO (주요 기능 시연)

### 1. 메인 페이지 및 여행 정보 탐색
서비스의 메인 화면입니다. 여행지 검색, 추천, 날씨 정보 등 주요 기능으로 빠르게 접근할 수 있습니다.

| 메인 페이지 (Index) | 지역별 여행지 추천 |
| :---: | :---: |
| <img src="https://github.com/user-attachments/assets/c3c4eedf-3383-4daa-b498-d63378cb5f3f" width="400" /> | <img src="https://github.com/user-attachments/assets/730d898f-98fa-42ce-9e50-461029b41873" width="400" /> |
| 직관적인 UI와 AI 챗봇 접근성 제공 | 지역별 필터링을 통한 관광지 카드 리스트 |

### 2. 지도 및 날씨 정보
카카오맵과 기상청 API를 활용하여 시각적인 정보를 제공합니다.

| 여행 지도 검색 | 여행지 날씨 정보 |
| :---: | :---: |
| <img src="https://github.com/user-attachments/assets/f4ac6af1-bdba-44e2-97af-8f9400ec2484" width="400" /> | <img src="https://github.com/user-attachments/assets/838e86e0-c374-4b98-9b18-a404590edb5d" width="400" /> |
| 키워드 검색 및 마커 표시 | 실시간 기상 상태 및 온도 확인 |

### 3. 사용자 인증 (Security)
Spring Security 기반의 안전한 로그인 및 회원가입 프로세스입니다.

| 로그인 화면 | 회원가입 |
| :---: | :---: |
| <img src="https://github.com/user-attachments/assets/07848460-4ff8-486f-b662-cad886108862" width="400" /> | <img src="https://github.com/user-attachments/assets/8a0c7843-60ae-46c1-829a-8a2168f29492" width="400" /> |

| 아이디/비밀번호 찾기 |
| :---: |
| <img src="https://github.com/user-attachments/assets/db1642c5-a567-4dd8-a074-92ef1464f23d" width="300" /> <img src="https://github.com/user-attachments/assets/f9d1b076-6a09-4695-9a00-51ad100250ef" width="300" /> |

### 4. 🤖 AI 챗봇 서비스
여행 계획 중 궁금한 점을 AI에게 실시간으로 질문하고 답변받을 수 있습니다.

<img src="https://github.com/user-attachments/assets/a9f4ba53-a905-463f-a967-4bc9c2e4d4ba" width="600" />

### 5. ✈️ 핵심 기능: AI 여행 일정 만들기
사용자가 선택한 조건에 맞춰 AI가 최적의 여행 코스를 생성합니다.

**Step 0: 기본 정보 입력** (날짜, 인원, 경유지 설정)
<img src="https://github.com/user-attachments/assets/a589e139-4898-4e72-80ef-93d2615ecfdd" width="800" />

**Step 1~3: 경로 설정** (출발지 -> 도착지 -> 테마 선택)
| 1단계: 출발지 선택 | 2단계: 도착지 선택 | 3단계: 테마 선택 |
| :---: | :---: | :---: |
| <img src="https://github.com/user-attachments/assets/71c588a4-39ec-4180-a1be-6140794858fa" width="250" /> | <img src="https://github.com/user-attachments/assets/4af2fa9d-3eb0-4056-a809-c177af797a05" width="250" /> | <img src="https://github.com/user-attachments/assets/f4388003-121e-4432-94b5-0061266d1537" width="250" /> |

**Step 4: 최종 결과 및 저장**
AI가 생성한 추천 경로와 관광지 리스트를 확인하고 저장합니다.

<img src="https://github.com/user-attachments/assets/44441eec-89df-4c34-bddc-53e0e8526236" width="800" />

### 6. 마이페이지 & 커뮤니티
저장된 일정을 관리하고 다른 사용자와 소통할 수 있습니다.

| 마이페이지 (일정 관리) | 커뮤니티 (게시판) |
| :---: | :---: |
| <img src="https://github.com/user-attachments/assets/0f725b26-2940-47a7-8380-ae2b4065fb4f" width="400" /> | <img src="https://github.com/user-attachments/assets/0cf6623f-6d11-4bbb-aab8-db1bc14bfb00" width="400" /> |
| **[저장된 일정 상세 보기]** <br> <img src="https://github.com/user-attachments/assets/c628b505-456b-4fd0-96f2-e2c013bbbeeb" width="400" /> | **[글 작성 및 조회]** <br> <img src="https://github.com/user-attachments/assets/e54df716-baef-4dbe-aab0-dc9637349d7a" width="400" /> |
