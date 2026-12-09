import java.util.*;
class Solution {
    public int solution(int[][] board, int[] moves) {
        Stack<Integer> basket = new Stack<>();
        int answer = 0;
        
        for (int move : moves) {
            int col = move - 1;
            
            for (int row=0; row<board.length; row++) {
                if (board[row][col] != 0) {
                    int doll = board[row][col];
                    board[row][col] = 0;
                    
                    if (!basket.isEmpty() && basket.peek() == doll) {
                        basket.pop();
                        answer += 2;
                    } else {
                        basket.push(doll);
                    }
                    break;
                }
            }
        }

        return answer;
    }
}

// 풀이전략, 핵심 아이디어
// 바깥쪽 반복문과 안쪽 반복문의 역할을 이해하는 것이 핵심
// stack 문법 익히기 -> 특히, 여기서 isEmpty() 없으면 오류난다는 것 기억하기
