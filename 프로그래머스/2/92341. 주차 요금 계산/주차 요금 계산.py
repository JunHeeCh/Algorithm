def solution(fees, records):
    answer = []
    dic = {}
    
    for record in records:
        arr = record.split()
        time = arr[0].split(":")
        timeToMin = int(time[0])*60+int(time[1])
        if arr[2] =="IN":
            timeToMin *= -1
        dic[arr[1]] = dic.get(arr[1],0)+timeToMin
    
    for k in sorted(dic):
        if dic[k]<=0:
            dic[k] += 23*60+59
            
        if dic[k] <= fees[0]:
            dic[k] = fees[1]
        else:
            rest = dic[k]-fees[0]
            if rest%fees[2]>0:
                dic[k] = fees[1]+(rest//fees[2]+1)*fees[3]
            else:
                dic[k] = fees[1]+(rest//fees[2])*fees[3]
        answer.append(dic[k])

    return answer