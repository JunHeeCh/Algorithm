def solution(x, y, n):
    
    inf = float('inf')
    dp = [inf]*(y+1)
    dp[x] = 0
    
    for i in range(x,y+1):
        if dp[i] == inf:
            continue
            
        for j in (i*2,i*3,i+n):
            if j <= y:
                dp[j] = min(dp[j], dp[i]+1)
    
    return dp[y] if dp[y]!=inf else -1

