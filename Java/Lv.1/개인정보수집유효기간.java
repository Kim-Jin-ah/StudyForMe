import java.util.*;
class Solution {
    public int[] solution(String today, String[] terms, String[] privacies) {
        int[] arr = new int[privacies.length];
        HashMap<String,Integer> map = new HashMap<>();
        
        for (String t : terms) {
            String[] term = t.split(" ");
            map.put(term[0],Integer.parseInt(term[1]));
        }
        
        int count = 0;
        for (String p : privacies) {
            String[] privacy = p.split(" ");
            int value = map.get(privacy[1]);
            
            String[] time = privacy[0].split("\\.");
            int year = Integer.parseInt(time[0]);
            int month = Integer.parseInt(time[1]);
            int day = Integer.parseInt(time[2]);
            
            int total = (year*12*28 + month*28 + day) + (value*28);
            arr[count++] = total;
        }
        
        String[] now = today.split("\\.");
        int y = Integer.parseInt(now[0]);
        int m = Integer.parseInt(now[1]);
        int d = Integer.parseInt(now[2]);
        int current = (y*12*28) + (m*28) + d;
        
        List<Integer> list = new ArrayList<>();
        for (int i=0; i<arr.length; i++) {
            if (arr[i] <= current) {
                list.add(i+1);
            }
        }
        
        int[] answer = new int[list.size()];
        for (int j=0; j<list.size(); j++) {
            answer[j] = list.get(j);
        }
        
        return answer;
    }
}

// 풀이전랻, 핵심 아이디어
// HashMap으로 약관 기관을 가져오고, 날짜를 일수로 변환한 다음, List<Integer>에 파기 대상 번호를 저장하는 흐름
// 만료일 비교 조건에서 "같은 날도 포함하는가"는 필수적으로 확인하기
