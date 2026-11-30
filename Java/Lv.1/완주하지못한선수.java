import java.util.HashMap;
class Solution {
    public String solution(String[] participant, String[] completion) {
        HashMap<String,Integer> map = new HashMap<>();
        
        for (String p:participant) {
            map.put(p,map.getOrDefault(p,0)+1);
        }
        for (String com : completion) {
            map.put(com,map.get(com)-1);
        }
        for (String name : map.keySet()) {
            if (map.get(name) > 0) {
                return name;
            }
        }
        return "";
    }
}

// 풀이전략, 핵심 아이디어
// HashMap을 사용하여 참가자 이름의 등장 횟수 저장 + 완주자 이름의 등장 횟수만큼 감소
// 횟수가 0 이상인 이름 반환
