class Solution {
    public int[] solution(String[] park, String[] routes) {
        int row = park.length;
        int col = park[0].length();
        
        int x = 0;
        int y = 0;
        
        for (int i=0; i<row; i++) {
            for (int j=0; j<col; j++) {
                if (park[i].charAt(j) == 'S') {
                    x = i;
                    y = j;
                }
            }
        }
        
        for (String route : routes) {
            String[] arr = route.split(" ");
            
            String direction = arr[0];
            int distance = Integer.parseInt(arr[1]);
            
            int nx = x;
            int ny = y;
            
            for (int i=0; i<distance; i++) {
                if (direction.equals("E")) {
                    ny++;
                } else if (direction.equals("W")) {
                    ny--;
                } else if (direction.equals("S")) {
                    nx++;
                } else if (direction.equals("N")) {
                    nx--;
                }
                
                if (nx < 0 || nx >= row || ny < 0 || ny >= col) {
                    break;
                }
                
                if (park[nx].charAt(ny) == 'X') {
                    break;
                }
            }
            
            if (nx >= 0 && nx < row && ny >= 0 && ny < col && park[nx].charAt(ny) != 'X') {
                x = nx;
                y = ny;
            }
        }
        return new int[]{x,y};
    }
}

// 풀이전략, 핵심 아이디어
// nx,ny로 먼저 이동을 검증하고, 성공했을 때만 x,y에 반영한다는 과정이 중요
// 실제 위치와 임시 위치를 분리하는 것이 핵심
