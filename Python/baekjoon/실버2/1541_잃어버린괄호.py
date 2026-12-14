import sys
# from io import StringIO

# test_input = """55-50+40
# """

# sys.stdin = StringIO(test_input)
input = sys.stdin.readline

def solve():
    expression = input()
    numbers = expression.split('-')
    answer = sum(map(int,numbers[0].split('+')))

    for num in numbers[1:]:
        answer -= sum(map(int,num.split('+')))

    return answer

if __name__ == "__main__":
    print(solve())

## 풀이전략, 핵심 아이디어
# - 뒤에 나오는 숫자들을 최대한 크게 묶어서 빼는 것이 핵심
# - 기준으로 식을 나눈 후 각각 합계를 구한 다음 빼기
