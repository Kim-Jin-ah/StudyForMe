class Solution {
    public int solution(String dartResult) {
        int[] score = new int[3];
        int idx = 0;
        
        for (int i=0; i<dartResult.length(); i++) {
            char c = dartResult.charAt(i);
            
            if (c >= '0' && c <= '9') {
                score[idx] = c - '0';
                
                if (c == '1' && dartResult.charAt(i+1) == '0') {
                    score[idx] = 10;
                    i++;
                }
            }
            else if (c == 'S') {
                score[idx] = (int)Math.pow(score[idx],1);
                idx++;
            }
            else if (c == 'D') {
                score[idx] = (int)Math.pow(score[idx],2);
                idx++;
            }
            else if (c == 'T') {
                score[idx] = (int)Math.pow(score[idx],3);
                idx++;
            }
            else if (c == '*') {
                score[idx - 1] *= 2;

                if (idx > 1) {
                    score[idx - 2] *= 2;
                }
            }
             else if (c == '#') {
                score[idx - 1] *= -1;
            }
        }
        return score[0] + score[1] + score[2];
    }
}

// 풀이전략,핵심 아이디어
// 다트 점수는 0~10점이기 때문에 1 다음에 0이 있으면 10점 처리를 하는 방식으로 진행해야함 주의.
// idx가 언제 증가하고, *와 #가 어느 점수에 적용되는지 이해하는 것이 우선.
// int[] score = new int[3]; 이걸 먼저 잡고 가는 것이 포인트
