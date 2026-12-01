def solution(numbers):
    answer = [-1]*len(numbers)
    
    li = []
    
    for i in range(len(numbers)):
        while len(li) > 0 and numbers[li[-1]] < numbers[i]:
            answer[li[-1]] = numbers[i]
            li.pop()
        
        li.append(i)
    return answer