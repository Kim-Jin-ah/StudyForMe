from collections import deque
def solution(board):
    n = len(board)
    
    dx = [-1,1,0,0]
    dy = [0,0,-1,1]
    
    INF = float('inf')
    cost = [[[INF]*4 for _ in range(n)] for _ in range(n)]
    queue = deque()
    
    for d in range(4):
        cost[0][0][d] = 0
        queue.append((0,0,d,0))
    
    while queue:
        x,y,direction,money = queue.popleft()
        
        for nd in range(4):
            nx = x + dx[nd]
            ny = y + dy[nd]
            
            if nx < 0 or ny < 0 or nx >= n or ny >= n:
                continue
                
            if board[nx][ny] == 1:
                continue
                
            if direction == nd:
                new_money = money + 100
            else:
                new_money = money + 600
                
            if new_money < cost[nx][ny][nd]:
                cost[nx][ny][nd] = new_money
                queue.append((nx,ny,nd,new_money))
                
    return min(cost[n-1][n-1])

## 풀이전략, 핵심 아이디어
# 일반 BFS보다 다익스트라에 가까운 문제
# 방향을 숫자로 관리해서 이전에 어느 방향으로 이동했는지 비교
# 최소를 찾아야 하므로 inf 사용
