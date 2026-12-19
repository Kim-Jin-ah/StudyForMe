def solution(s):
    answer = 1
    
    for i in range(len(s)):
        left = i
        right = i
        while left >= 0 and right < len(s) and s[left] == s[right]:
            answer = max(answer,right-left+1)
            left -= 1
            right += 1
        
        left = i
        right = i+1
        while left >= 0 and right < len(s) and s[left] == s[right]:
            answer = max(answer,right-left+1)
            left -= 1
            right += 1
            
    return answer

## 풀이전략, 핵심 아이디어
# 팰린드롬은 중심이 문자 하나일 수도 있고, 문자 두 개 사이의 빈 공간일 수도 있으므로, 홀수와 짝수 중심 모두 검사해야함 주의!
# 최댓값만 필요하기 때문에 max(answer,length)로 갱신하는 방법 사용
