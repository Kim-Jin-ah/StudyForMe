import sys
# from io import StringIO

# test_input = """3 4
# 0000
# 0010
# 0000
# 1001
# 1011
# 1001
# """

# sys.stdin = StringIO(test_input)
input = sys.stdin.readline

def solve():
    n,m = map(int,input().split())
    A = [list(map(int,input().strip())) for _ in range(n)]
    B = [list(map(int,input().strip())) for _ in range(n)]

    def flip(x,y):
        for i in range(x,x+3):
            for j in range(y,y+3):
                A[i][j] = 1 - A[i][j]

    answer = 0

    for i in range(n-2):
        for j in range(m-2):
            if A[i][j] != B[i][j]:
                flip(i,j)
                answer += 1

    if A == B:
        return answer
    else:
        return -1

if __name__ == "__main__":
    print(solve())

## 풀이전략, 핵심 아이디어
# 왼쪽 위부터 확인하면서 A와 B의 값이 다르면 뒤집는다 가 핵심
# 이후 마지막에 두 행렬이 같은지 비교. 
# 이미 지나온 곳의 위치를 맞게 바꿀 수 없으므로 다르면 무조건 바꿔야함!
