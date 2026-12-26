import java.util.*;
class Solution {
    public int solution(int[] mats, String[][] park) {
        int answer = -1;
        Arrays.sort(mats);
        
        for (int k=mats.length-1; k>=0; k--) {
            int size = mats[k];
            
            if (size > park.length || size > park[0].length) {
                continue;
            }
            
            for (int i=0; i<=park.length-size; i++) {
                for (int j=0; j<=park[0].length-size; j++) {
                    boolean possible = true;
                    
                    for (int r=i; r<i+size; r++) {
                        for (int c=j; c<j+size; c++) {
                            if (!park[r][c].equals("-1")) {
                                possible = false;
                                break;
                            }
                        }
                        if (!possible) {
                            break;
                        }
                    }
                    if (possible) {
                        return size;
                    }
                }
            }
        }
        return answer;
    }
}

// 풀이전략, 핵심 아이디어
// 큰 돗자리부터 확인해서 처음으로 놓을 수 있는 크기를 반환하는 것이 핵심
// boolean 활용 연습하기!
