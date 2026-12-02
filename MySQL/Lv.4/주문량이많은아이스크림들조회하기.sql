SELECT H.FLAVOR
FROM FIRST_HALF H
JOIN (SELECT FLAVOR, SUM(TOTAL_ORDER) AS TOTAL
        FROM JULY
        GROUP BY FLAVOR) J
ON H.FLAVOR = J.FLAVOR
ORDER BY (H.TOTAL_ORDER + J.TOTAL) DESC
LIMIT 3;

-- 풀이전략, 핵심 아이디어
-- 서브쿼리를 활용해서 7월 주문량을 먼저 집계한 뒤 조인하는 방식
-- 메인쿼리에서 GROUP BY()하고 SUM()을 사용해도 같은 결과
