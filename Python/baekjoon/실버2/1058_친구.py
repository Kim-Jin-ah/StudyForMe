import sys
# from io import StringIO

# test_input = """5
# NYNNN
# YNYNN
# NYNYN
# NNYNY
# NNNYN
# """

# sys.stdin = StringIO(test_input)
input = sys.stdin.readline

def solve():
    n = int(input())
    graph = [(input().strip()) for _ in range(n)]
    answer = 0
    
    for i in range(n):
        count = 0
        for j in range(n):
            if i == j:
                continue

            if graph[i][j] == "Y":
                count += 1
            else:
                for k in range(n):
                    if graph[i][k] == "Y" and graph[k][j] == "Y":
                        count += 1
                        break

        answer = max(answer,count)

    return answer

if __name__ == "__main__":
    print(solve())

## 풀이전략, 핵심 아이디어
# 직접 친구 및 친구의 친구를 확인하는 방식으로 중간 친구 k를 이해하는 것이 핵심
# BFS로 푼다면 큐에 (노드,거리)를 함께 저장해 특정거리(2)까지만 탐색
