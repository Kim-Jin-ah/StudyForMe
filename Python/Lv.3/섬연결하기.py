def solution(n, costs):
    parent = [i for i in range(n)]
    
    def find(x):
        if parent[x] != x:
            parent[x] = find(parent[x])
        return parent[x]
    
    def union(a,b):
        a = find(a)
        b = find(b)
        
        if a == b:
            return False
        
        parent[b] = a
        return True
    
    costs.sort(key=lambda x:x[2])
    total = 0
    
    for a,b,cost in costs:
        if union(a,b):
            total += cost
            
    return total

## 풀이전략, 핵심 아이디어
# find(x)로 x가 속한 그룹의 대표 번호 찾기(경로 압축)
# union(a,b)로 두 섬이 다른 그룹이면 하나로 연결하기
# parent[b]=a로 b그룹의 대표를 a그룹에 연결하기
