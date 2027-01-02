def solution(phone_book):
    phone_book.sort()
    
    for i in range(len(phone_book)-1):
        if phone_book[i+1].startswith(phone_book[i]):
            return False
        
    return True

## 풀이전략, 핵심 아이디어
# 정렬 생각을 바로 못해서 헤멘 게 너무 아쉬운 문제,,
# 문제를 보고 바로 어떻게 풀어야 쉬울지 찾는 연습 필요함
# 간단한데 어렵게 생각하지 말기! 제발 간단하게 생각하자
