import java.util.HashMap;
class Solution {
    public String solution(String[] survey, int[] choices) {
        HashMap<Character,Integer> map = new HashMap<>();
        String types = "RTCFJMAN";
        
        for (int i=0; i<types.length(); i++) {
            map.put(types.charAt(i),0);
        }
        
        for (int i=0; i<survey.length; i++) {
            char first = survey[i].charAt(0);
            char second = survey[i].charAt(1);
            
            int choice = choices[i];
            
            if (choice < 4) {
                map.put(first,map.get(first)+(4-choice));
            } else if (choice > 4) {
                map.put(second,map.get(second)+(choice-4));
            }
        }
        
        StringBuilder answer = new StringBuilder();
        String[] pairs = {"RT","CF","JM","AN"};
        
        for (String pair : pairs) {
            char first = pair.charAt(0);
            char second = pair.charAt(1);
            
            if (map.get(first) >= map.get(second)) {
                answer.append(first);
            } else {
                answer.append(second);
            }
        }
        return answer.toString();
    }
}

// 풀이전략, 핵심 아이디어
// 질문 하나씩 점수를 누적하고, 마지막에 유형별로 비교하는 흐름이 핵심
// HashMap 문법 외우기
