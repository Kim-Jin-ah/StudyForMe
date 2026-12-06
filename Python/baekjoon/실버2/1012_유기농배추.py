import sys
from collections import deque
# from io import StringIO

# test_input = """2
# 10 8 17
# 0 0
# 1 0
# 1 1
# 4 2
# 4 3
# 4 5
# 2 4
# 3 4
# 7 4
# 8 4
# 9 4
# 7 5
# 8 5
# 9 5
# 7 6
# 8 6
# 9 6
# 10 10 1
# 5 5
# """

# sys.stdin = StringIO(test_input)
input = sys.stdin.readline

def solve():
    t = int(input())
    answers = []

    for _ in range(t):
        m,n,k = map(int,input().split())
        board = [[0]*m for _ in range(n)]
        for _ in range(k):
            x,y = map(int,input().split())
            board[y][x] = 1

        directions = [(0,1),(1,0),(-1,0),(0,-1)]
        answer = 0

        for i in range(n):
            for j in range(m):
                if board[i][j] == 1:
                    answer += 1

                    queue = deque([(i,j)])
                    board[i][j] = 0

                    while queue:
                        x,y = queue.popleft()
                        for dx,dy in directions:
                            nx = x+dx
                            ny = y+dy

                            if 0<=nx<n and 0<=ny<m:
                                if board[nx][ny] == 1:
                                    board[nx][ny] = 0
                                    queue.append((nx,ny))

        answers.append(answer)
    return "\n".join(map(str,answers))

if __name__ == "__main__":
    print(solve())

## 풀이전략, 핵심 아이디어
# bfs 기본 문제
# 테스트 케이스가 여러개인 경우 input을 어떻게 넣는지 기억해두기
