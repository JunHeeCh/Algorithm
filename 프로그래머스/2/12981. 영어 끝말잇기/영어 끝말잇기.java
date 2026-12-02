import java.util.*;


class Solution {
    public int[] solution(int n, String[] words) {
        int[] answer = {0,0};
        
        Set<String> set = new HashSet();
        
        for(int i=0; i<words.length; i++){
            if(set.contains(words[i]) || (i>0 && words[i-1].charAt(words[i-1].length()-1) != words[i].charAt(0))){
                return new int[]{(i%n)+1, (i/n)+1};
            }
            set.add(words[i]);
        }
        return answer;
    }
}