import sys
from io import StringIO

test_input = """55-50+40
"""

sys.stdin = StringIO(test_input)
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
