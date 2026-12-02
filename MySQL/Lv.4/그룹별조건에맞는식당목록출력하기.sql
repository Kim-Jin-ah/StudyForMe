SELECT M.MEMBER_NAME, R.REVIEW_TEXT, DATE_FORMAT(R.REVIEW_DATE, '%Y-%m-%d') AS REVIEW_DATE
FROM REST_REVIEW R
JOIN MEMBER_PROFILE M
ON R.MEMBER_ID = M.MEMBER_ID
WHERE R.MEMBER_ID = (SELECT MEMBER_ID
                        FROM REST_REVIEW
                        GROUP BY MEMBER_ID
                        ORDER BY COUNT(*) DESC
                        LIMIT 1)
ORDER BY R.REVIEW_DATE, R.REVIEW_TEXT;

-- 풀이전략, 핵심 아이디어
-- 회원별 리뷰 개수를 먼저 구하고, 그 중 가장 많은 회원을 선택해서 메인 WHERE에 넣는 것이 핵심
-- 날짜 형식 맞춰서 출력하는 것 확인
