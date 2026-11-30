def solution(stones, k):
    left = 1
    right = max(stones)
    
    while left <= right:
        mid = (left + right) // 2
        
        count = 0
        possible = True
        
        for stone in stones:
            if stone < mid:
                count += 1
            else:
                count = 0
            
            if count >= k:
                possible = False
                break
        
        if possible:
            left = mid + 1
        else:
            right = mid - 1
            
    return right

## 풀이전략, 핵심 아이디어
# 가능과 불가능이 나뉘는 구조를 이용하여 이분 탐색 진행
# 이분 탐색이 끝나면 left와 right가 교차하므로 right를 반환해야함
# 돌의 숫자가 mid와 같다면 밟을 수 있으므로 stone < mid 인 것 주의('='빼야함)
