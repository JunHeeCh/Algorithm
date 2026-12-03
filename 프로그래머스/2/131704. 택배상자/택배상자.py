def solution(order):
    target = 0
    
    stack = []
    for i in range(1, len(order)+1):
        stack.append(i)
        # while stack 이게 가능한건지 궁금함 , 리스트도 이렇게 존재함 여부를 가를 수 있나
        while stack and stack[-1]==order[target]:
            stack.pop()
            target += 1
    return target