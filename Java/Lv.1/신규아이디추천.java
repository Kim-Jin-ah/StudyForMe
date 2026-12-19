class Solution {
    public String solution(String new_id) {
        new_id = new_id.toLowerCase();
        new_id = new_id.replaceAll("[^a-z0-9._-]", "");
        new_id = new_id.replaceAll("\\.+", ".");
        new_id = new_id.replaceAll("^\\.|\\.$", "");
        
        if (new_id.isEmpty()) {
            new_id = "a";
        }
        if (new_id.length() >= 16) {
            new_id = new_id.substring(0,15);
        }
        new_id = new_id.replaceAll("\\.$", "");
        
        while (new_id.length() < 3) {
            new_id += new_id.charAt(new_id.length() - 1);
        }
        
        return new_id;
    }
}

// 풀이전략, 핵심 아이디어
// 정규표현식을 사용하는 문제
// 문자열 변환 메서드를 단계별로 적용하는 과정 이 핵심
