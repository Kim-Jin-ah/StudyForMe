from collections import deque
def solution(n, vertex):
    board = [[] for _ in range(n+1)]
    for a,b in vertex:
        board[a].append(b)
        board[b].append(a)
    
    dist = [-1]*(n+1)
    dist[1] = 0
    queue = deque([1])
    while queue:
        now = queue.popleft()
        for i in board[now]:
            if dist[i] == -1:
                dist[i] = dist[now]+1
                queue.append(i)
                
    max_count = max(dist)
    
    return dist.count(max_count)

## 풀이전략, 핵심 아이디어
# 앞서 풀었던 부대복귀 문제와 풀이 구조가 거의 같은 문제
# 부대복귀는 목적지에서 BFS를 시작했고, 이 문제는 1번에서 BFS가 시작한다는 차이만 있음
