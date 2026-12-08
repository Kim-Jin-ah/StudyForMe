def solution(n, times):
    left = 1
    right = max(times) * n
    
    while left <= right:
        mid = (left+right) // 2
        total = 0
        
        for time in times:
            total += mid // time
        
        if total >= n:
            right = mid - 1
        else:
            left = mid + 1
    
    return left

## 풀이전략, 핵심 아이디어
# 정답을 직접 찾는 대신, 중간값을 정하고 그 값이 가능한지 확인하는 방식
# 징검다리 건너기 풀이와 비슷함 참고
