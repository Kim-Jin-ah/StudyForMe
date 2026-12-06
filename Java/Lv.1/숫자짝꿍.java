class Solution {
    public String solution(String X, String Y) {
        int[] countX = new int[10];
        int[] countY = new int[10];
        
        for (int i=0; i<X.length(); i++) {
            countX[X.charAt(i) - '0']++;
        }
        for (int i=0; i<Y.length(); i++) {
            countY[Y.charAt(i) - '0']++;
        }
        
        StringBuilder answer = new StringBuilder();
        for (int r=9; r>=0; r--) {
            int count = Math.min(countX[r],countY[r]);
            for (int k=0; k<count; k++) {
                answer.append(r);
            }
        }
        
        if (answer.length() == 0) {
            return "-1";
        }
        
        if (answer.charAt(0) == '0') {
            return "0";
        }
        
        return answer.toString();
    }
}

// 풀이전략, 핵심 아이디어
// 숫자를 정수형으로 반환할 필요 없이 문자열 상태에서 각 숫자의 등장 횟수 세기
// int[] 배열의 크기를 10으로 만들어 숫자 0~9 각각의 등장 횟수를 인덱스로 관리 -> 방법 활용하기
