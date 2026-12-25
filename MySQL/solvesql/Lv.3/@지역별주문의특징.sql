SELECT
    REGION AS Region,
    COUNT(DISTINCT CASE
        WHEN CATEGORY = 'Furniture' THEN ORDER_ID
    END) AS Furniture,
    COUNT(DISTINCT CASE
        WHEN CATEGORY = 'Office Supplies' THEN ORDER_ID
    END) AS `Office Supplies`,
    COUNT(DISTINCT CASE
        WHEN CATEGORY = 'Technology' THEN ORDER_ID
    END) AS Technology
FROM records
GROUP BY REGION
ORDER BY REGION ASC;

-- 풀이전략, 핵심 아이디어
-- JOIN 없이 하나의 테이블에서 조건별 집계 수행
-- sql에서 피벗 테이블 만들 때 -> CASE WHEN + COUNT(DISTINCT) 조합 자주 사용 기억!
