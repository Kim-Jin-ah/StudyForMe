SELECT a.name
FROM athletes a
JOIN records r
On a.id = r.athlete_id
JOIN games g
On r.game_id = g.id
JOIN teams t
On r.team_id = t.id
WHERE g.year >= 2000 and r.medal is not NULL
GROUP BY a.id, a.name
HAVING COUNT(DISTINCT t.team) >= 2
ORDER BY a.name;

-- 풀이전략, 핵심 아이디어
-- count(distinct)로 중복을 제외한 개수를 세야한다는 것이 포인트
-- 서로 어떤 연결관계인지 이해하고 연결하기
