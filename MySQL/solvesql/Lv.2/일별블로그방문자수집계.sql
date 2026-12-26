SELECT event_date_kst as dt, COUNT(DISTINCT user_pseudo_id) as users
FROM ga
WHERE event_date_kst >= '2021-08-02' and event_date_kst < '2021-08-10'
GROUP BY event_date_kst
ORDER BY dt;

-- 풀이전략, 핵심 아이디어
-- 하루동안 로그를 한 번 이상 남긴 사용자 수를 구하는 것이므로 DISTINCT 사용해야함(방문기록수 아님 주의)
-- DISTINCT가 GROUP BY로 나눈 각 날짜 안에서 사용자를 중복없이 세는 역할 수행
