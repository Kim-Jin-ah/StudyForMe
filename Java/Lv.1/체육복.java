class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        int[] clothes = new int[n+1];
        
        for (int i = 1; i <= n; i++) {
            clothes[i] = 1;
        }
        
        for (int i : lost) {
            clothes[i]--;
        }

        for (int i : reserve) {
            clothes[i]++;
        }
        
         for (int i = 1; i <= n; i++) {
            if (clothes[i] == 0) {
                if (i > 1 && clothes[i - 1] == 2) {
                    clothes[i - 1]--;
                    clothes[i]++;
                }
                else if (i < n && clothes[i + 1] == 2) {
                    clothes[i + 1]--;
                    clothes[i]++;
                }
            }
        }
        
        int answer = 0;

        for (int i = 1; i <= n; i++) {
            if (clothes[i] > 0) {
                answer++;
            }
        }
        
        return answer;
    }
}

// 풀이전략, 핵심 아이디어
// 학생별 체육복 개수를 배열 하나로 관리해 상태를 파악하기 쉽게 만드는 방식
// lost와 reverse에 동시에 포함된 학생 먼저 정상적으로 처리하는 것이 가장 중요한 포인트
