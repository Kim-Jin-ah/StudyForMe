import sys
from io import StringIO

# test_input = """4
# 2 1 1 0
# """

# sys.stdin = StringIO(test_input)
input = sys.stdin.readline

def solve():
    n = int(input())
    people = list(map(int,input().split()))
    answer = [0]*n

    for i in range(n):
        count = 0
        for j in range(n):
            if answer[j] == 0:
                if count == people[i]:
                    answer[j] = i+1
                    break
                count += 1

    return answer

if __name__ == "__main__":
    print(*solve())

## 풀이전략, 핵심 아이디어
# 키가 작은 사람부터 배치
# 이미 배치된 사람은 현재 사람보다 키가 작으므로 조건에 영향을 주지 않는 것 활용
