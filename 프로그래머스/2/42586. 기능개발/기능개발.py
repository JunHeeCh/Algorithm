def solution(progresses, speeds):
    answer = []
    
    days = []
    for i in range(len(speeds)):
        days.append((100-progresses[i])//speeds[i])
        if (100-progresses[i])%speeds[i] != 0:
            days[-1] += 1

    now = days[0]
    cnt = 1
    
    for i in range(1, len(days)):
        if now >= days[i]:
            cnt += 1
        else:
            answer.append(cnt)
            now = days[i]
            cnt = 1
    answer.append(cnt)
    return answer