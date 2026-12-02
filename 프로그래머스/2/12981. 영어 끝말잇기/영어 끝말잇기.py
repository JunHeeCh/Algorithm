def solution(n, words):

    s = set()
    for i,word in enumerate(words):
        if word in s or (i>0 and words[i-1][-1] != words[i][0]):
            return [(i%n)+1,(i//n)+1]
        s.add(word)
    return [0,0]