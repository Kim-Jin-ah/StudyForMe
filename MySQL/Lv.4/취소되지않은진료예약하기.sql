SELECT A.APNT_NO, P.PT_NAME, P.PT_NO, A.MCDP_CD, D.DR_NAME, A.APNT_YMD
FROM APPOINTMENT A
JOIN PATIENT P
ON A.PT_NO = P.PT_NO
JOIN DOCTOR D
ON A.MDDR_ID = D.DR_ID
WHERE DATE(A.APNT_YMD) = '2022-04-13' AND A.APNT_CNCL_YN = 'N' AND A.MCDP_CD = 'CS'
ORDER BY A.APNT_YMD;

-- 풀이전략, 핵심 아이디어
-- 세 테이블을 연결한 후
-- 예약 날짜 조건, 취소되지 않은 예약 조건, 진료과 조건을 필터링 한 후 오름차순 정렬
-- 예약일 컬럼이 Datetime이여도 범위 조건을 사용하는 방법 있음 -> A.APNT_YMD >= '2022-04-13'AND A.APNT_YMD < '2022-04-14'
