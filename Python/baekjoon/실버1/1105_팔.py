import sys
# from io import StringIO

# test_input = """1 10
# """
# sys.stdin = StringIO(test_input)
input = sys.stdin.readline

def solve():
    L,R = input().split()
    answer = 0

    if len(L) == len(R):
        for i in range(len(L)):
            if L[i] == R[i]:
                if L[i] == "8":
                    answer += 1
            else:
                break

    return answer

if __name__ == "__main__":
    print(solve())

## 풀이전략, 핵심 아이디어
# 숫자 범위를 직접 순회하는 것이 아닌, 반드시 포함될 수밖에 없는 8만 찾아내는 그리디 방식
# 앞에서부터 같은 위치에 8이 있으면 카운트하고, 아니면 종료
# 단순하게 답이 나올 수 있는 원리 생각하는 연습 필요!!
