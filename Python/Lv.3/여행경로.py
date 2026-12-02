def solution(tickets):
    tickets.sort()
    visited = [False] * len(tickets)
    path = ["ICN"]
    
    def dfs(now,count):
        if count == len(tickets):
            return True
        
        for i in range(len(tickets)):
            start,end = tickets[i]
            
            if start == now and not visited[i]:
                visited[i] = True
                path.append(end)
                
                if dfs(end,count+1):
                    return True
                
                path.pop()
                visited[i] = False
        
        return False
    
    dfs("ICN",0)
    return path

## 풀이전략, 핵심 아이디어
# dfs()가 호출되고 return True가 전달되면서 어떻게 최종 path가 변환되는지 호출 순서 추적하면서 풀이하기
# dfs 순서 먼저 생각하고 코드 작성해보는 연습하자
