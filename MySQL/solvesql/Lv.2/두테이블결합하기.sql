SELECT DISTINCT R.athlete_id
FROM records R
JOIN events E
On R.event_id = E.id
WHERE E.sport = 'Golf';

-- solvesql의 문제 형식 익히는 용도로 풀이
