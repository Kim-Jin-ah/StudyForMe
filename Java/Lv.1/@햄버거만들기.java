class Solution {
    public int solution(int[] ingredient) {
        int[] stack = new int[ingredient.length];
        int top = 0;
        int answer = 0;
        
        for (int i=0; i<ingredient.length; i++) {
            stack[top] = ingredient[i];
            top++;
            
            if (top >= 4) {
                if (stack[top - 4] == 1 &&
                    stack[top - 3] == 2 &&
                    stack[top - 2] == 3 &&
                    stack[top - 1] == 1) {

                    top -= 4;
                    answer++;
                }
            }
        }
        return answer;
    }
}

// 풀이전략, 핵심 아이디어
// 일반적인 배열처럼 앞에서부터 삭제하고 다시 정렬하는 것이 아닌
// 햄버거를 만들고 나서도 앞에 남은 재료가 유지되어 있어 다음 햄버거를 만들 때 이전 재료를 다시 활용할 수 있도록
// 스택 구조 사용
// 이번 풀이 과정 외우자!
