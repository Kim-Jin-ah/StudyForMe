SELECT day, time, ROUND(AVG(TIP),2) AS avg_tip, ROUND(AVG(SIZE),2) AS avg_size
FROM tips
GROUP BY day, time
ORDER BY day, time;

-- solvesql 형식 연습용
