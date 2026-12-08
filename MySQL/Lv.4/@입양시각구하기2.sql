WITH RECURSIVE HOURS AS (
    SELECT 0 AS HOUR
    UNION ALL
    SELECT HOUR + 1
    FROM HOURS
    WHERE HOUR < 23
)
SELECT H.HOUR, COUNT(A.ANIMAL_ID) AS COUNT
FROM HOURS H
LEFT JOIN ANIMAL_OUTS A
ON H.HOUR = HOUR(A.DATETIME)
GROUP BY H.HOUR
ORDER BY H.HOUR;

-- 풀이전략, 핵심 아이디어
-- 재귀 CTE를 이용하는 방법으로 0부터 23까지의 숫자를ㄹ 먼저 만든 다음, 실제 입양 데이터와 연결해서 집계
-- 변수를 사용하는 방법도 있음
SET @HOUR = -1;

SELECT
    (@HOUR := @HOUR + 1) AS HOUR,
    (SELECT COUNT(*)
     FROM ANIMAL_OUTS
     WHERE HOUR(DATETIME) = @HOUR) AS COUNT
FROM ANIMAL_OUTS
WHERE @HOUR < 23;

-- 문제의 핵심은 데이터가 존재하는 시간만 집계하는 것이 아니라, 존재하지 않는 시간까지 0으로 출력하는 것!!
