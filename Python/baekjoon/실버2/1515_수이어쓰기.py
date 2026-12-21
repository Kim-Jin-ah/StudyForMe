import sys
# from io import StringIO

# test_input = """234092
# """

# sys.stdin = StringIO(test_input)
input = sys.stdin.readline

def solve():
    s = input().strip()

    idx = 0
    num = 0

    while idx < len(s):
        num += 1

        for digit in str(num):
            if idx < len(s) and s[idx] == digit:
                idx += 1

    return num

if __name__ == "__main__":
    print(solve())

## 풀이전략, 핵심 아이디어
# 입력함수 넣는 것 주의
# num을 str로 변경해서 넣는 생각의 전환 필요
