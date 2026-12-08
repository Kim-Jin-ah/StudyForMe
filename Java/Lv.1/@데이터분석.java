import java.util.*;

class Solution {
    public int[][] solution(int[][] data, String ext, int val_ext, String sort_by) {

        HashMap<String, Integer> map = new HashMap<>();

        map.put("code", 0);
        map.put("date", 1);
        map.put("maximum", 2);
        map.put("remain", 3);

        int extIndex = map.get(ext);
        int sortIndex = map.get(sort_by);

        List<int[]> filtered = new ArrayList<>();

        for (int i = 0; i < data.length; i++) {
            if (data[i][extIndex] < val_ext) {
                filtered.add(data[i]);
            }
        }

        filtered.sort((a, b) ->
            Integer.compare(a[sortIndex], b[sortIndex])
        );

        return filtered.toArray(new int[filtered.size()][]);
    }
}

// 풀이전략, 핵심 아이디어
// 문자열을 인덱스로 빠르게 바꾸기 위해 문자열과 숫자를 연결할 때 유용한 HashMap 사용
// 풀이과정 기억해두기
