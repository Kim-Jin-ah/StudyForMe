class Solution {
    public int[] solution(String[] wallpaper) {

        int minRow = wallpaper.length;
        int minCol = wallpaper[0].length();

        int maxRow = 0;
        int maxCol = 0;

        for (int i = 0; i < wallpaper.length; i++) {
            for (int j = 0; j < wallpaper[i].length(); j++) {

                if (wallpaper[i].charAt(j) == '#') {

                    minRow = Math.min(minRow, i);
                    minCol = Math.min(minCol, j);

                    maxRow = Math.max(maxRow, i + 1);
                    maxCol = Math.max(maxCol, j + 1);
                }
            }
        }

        return new int[]{minRow, minCol, maxRow, maxCol};
    }
}

// 풀이전략, 핵심 아이디어
// 바탕화면에서 파일이 있는 가장 왼쪽 위 좌표와 가장 오른쪽 아래 좌표를 찾는 것이 핵심
// 최댓값, 최솟값 계산 활용 문제에 익숙해지기
