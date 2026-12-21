class Solution {
    public int solution(int[] schedules, int[][] timelogs, int startday) {
        int answer = 0;
        
        for (int i=0; i<schedules.length; i++) {
            int limit = schedules[i] + 10;
            
            int hour = limit / 100;
            int minute = limit % 100;
            
            if (minute >= 60) {
                hour++;
                minute -= 60;
            }
            limit = hour*100 + minute;
            
            boolean success = true;
            for (int j=0; j<7; j++) {
                int day = (startday + j - 1) % 7 + 1;
                
                if (day == 6 || day == 7) {
                    continue;
                }
                
                if (timelogs[i][j] > limit) {
                    success = false;
                    break;
                }
            }
            if (success) {
                answer++;
            }
        }
        return answer;
    }
}

// 풀이전략, 핵심 아이디어
// 시간과 분을 나누어 게산 후 다시 찾기
// 요일이 7일마다 반복된다는 특성을 이용해 숫자 찾기
