SELECT day, SUM(total_bill) as revenue_daily
FROM tips
GROUP BY day
HAVING SUM(total_bill) >= 1000
ORDER BY revenue_daily DESC;

-- 풀이전략, 핵심 아이디어
-- HAVING과 WHERE의 차이점 구분하는 연습에 좋은 문제
-- 심화 문제 풀어보기
