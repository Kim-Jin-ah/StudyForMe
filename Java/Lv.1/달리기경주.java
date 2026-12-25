import java.util.*;
class Solution {
    public String[] solution(String[] players, String[] callings) {
        HashMap<String,Integer> map = new HashMap<>();
        
        for (int i=0; i<players.length; i++) {
            map.put(players[i],i);
        }
        
        for (String name : callings) {
            int idx = map.get(name);
            
            String front = players[idx-1];
            
            players[idx-1] = name;
            players[idx] = front;
            
            map.put(name,idx-1);
            map.put(front,idx);
        }
        
        return players;
    }
}

// 풀이전략, 핵심 아이디어
// 현재 선수의 인덱스를 찾고, 바로 앞 선수 찾기
// 그 후, 두 선수의 위치를 바꾸고 HashMap도 함께 수정
// 너무 복잡하게 생각하지 않기!!
