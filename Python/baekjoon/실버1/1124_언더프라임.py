import sys
# from io import StringIO

# test_input = """2 10
# """

# sys.stdin = StringIO(test_input)
input = sys.stdin.readline

def solve():
    a,b = map(int,input().split())

    is_prime = [True] * (b + 1)
    is_prime[0] = False
    is_prime[1] = False

    for i in range(2, int(b ** 0.5) + 1):
        if is_prime[i]:
            for j in range(i * i, b + 1, i):
                is_prime[j] = False

    spf = list(range(b + 1))

    for i in range(2, int(b ** 0.5) + 1):
        if spf[i] == i:
            for j in range(i * i, b + 1, i):
                if spf[j] == j:
                    spf[j] = i

    answer = 0

    for num in range(a, b + 1):
        x = num
        count = 0

        while x > 1:
            x //= spf[x]
            count += 1

        if is_prime[count]:
            answer += 1

    return answer

if __name__ == "__main__":
    print(solve())

## 풀이전략, 핵심 아이디어
# 같은 소인수가 여러번 나와도 각각 개수에 포함한다는 점이 핵심
# 에라토스테네스의 체 활용
# 소인수의 종류를 세는 게 아니라 중복을 포함한 전체 개수를 세야한다는 차이를 이해하는 게 핵심
