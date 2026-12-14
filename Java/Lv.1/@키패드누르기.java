class Solution {
    public String solution(int[] numbers, String hand) {
        StringBuilder answer = new StringBuilder();
        int left = 10;
        int right = 12;
        
        for (int num : numbers) {
            if (num == 0) {
                num = 11;
            }
            
            if (num == 1 || num == 4 || num == 7) {
                answer.append("L");
                left = num;
            }
            else if (num == 3 || num == 6 || num == 9) {
                answer.append("R");
                right = num;
            }
            else {
                int leftDist = getDistance(left,num);
                int rightDist = getDistance(right,num);
                if (leftDist < rightDist) {
                    answer.append("L");
                    left = num;
                }
                else if (leftDist > rightDist) {
                    answer.append("R");
                    right = num;
                }
                else {
                    if (hand.equals("left")) {
                        answer.append("L");
                        left = num;
                    }
                    else {
                        answer.append("R");
                        right = num;
                    }
                }
            }
        }
        return answer.toString();
    }
    
    private int getDistance(int a,int b) {
        int ax = (a-1) % 3;
        int ay = (a-1) / 3;
        
        int bx = (b-1) % 3;
        int by = (b-1) / 3;
        
        return Math.abs(ax-bx) + Math.abs(ay-by);
    }
}

// 풀이전략, 핵심 아이디어
// 손가락의 현재 위치를 계속 갱신하는 것이 핵심
// getDistance()에서 좌표를 구하기 위해 %3, /3 넣는 것 기억해두기
