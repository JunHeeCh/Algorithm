import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        
        int[] need = new int[progresses.length];
        
        for(int i=0; i<need.length; i++){
            need[i] = (100-progresses[i])/speeds[i];
            if((100-progresses[i])%speeds[i]!=0){
                need[i]++;
            }
        }
        
        List<Integer> list = new ArrayList();
        int now = need[0];
        int cnt = 1;
        for(int i=1; i<need.length; i++){
            if(need[i]<=now){
                cnt++;
            }else{
                list.add(cnt);
                now = need[i];
                cnt = 1;
            }
        }
        list.add(cnt);
        
        int[] answer = new int[list.size()];
        for(int i=0; i<list.size(); i++){
            answer[i] = list.get(i);
        }
        return answer;
    }
}
