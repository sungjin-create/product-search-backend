# 🔍 ElasticSearch 성능 실험 포트폴리오

> MySQL의 한계를 데이터로 증명하고, ElasticSearch로 해결하는 과정을 기록한 포트폴리오

---

## 💡 왜 이 프로젝트를 시작했는가

커머스 서비스에서 상품 검색 기능을 구현할 때
MySQL LIKE 쿼리는 데이터가 늘어날수록 기하급수적으로 느려진다.

이 문제를 **수치로 증명**하고, ElasticSearch가 실제로 얼마나
효과적인 해결책인지 4가지 실험으로 검증했다.

---

## 🧪 실험 목록

| 실험                                           | 주제 | 핵심 결과 |
|----------------------------------------------|------|----------|
| [실험 1](./experiment-1-performance/README.md) | MySQL vs ES 성능 비교 | ES가 51배 빠름 |
| [실험 2](./experiment-2-analyzer)              | 한국어 Analyzer 비교  | 동의어 설정 시 검색 결과 2.4배 증가 |
| [실험 3](./experiment-3-autocomplete)          | 자동완성 구현 방식 비교 | Completion Suggester가 가장 빠름 |
| [실험 4](./experiment-4-elk)                   | 실시간 로그 분석       | 초당 1000건 처리, 실시간 대시보드 |

---

## 🛠 기술 스택

- Java 17, Spring Boot 4.0.5
- ElasticSearch 9.3.3, Kibana
- PostgreSQL 18.3

---

## 📌 핵심 인사이트

1. **데이터가 10배 늘어날 때** MySQL은 7배 느려지지만 ES는 2배 미만으로 증가
2. **Analyzer 설정 하나**로 한국어 검색 품질이 완전히 달라진다
3. **자동완성은 구현 방식**에 따라 응답속도가 10배 이상 차이난다