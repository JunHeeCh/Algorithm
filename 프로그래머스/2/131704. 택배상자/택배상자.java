import java.util.*;

class Solution {
    public int solution(int[] order) {        
        int answer = 0;
        
        Set<Integer> set = new HashSet(); 
        int location = 1; 
        
        for(int i=0; i<order.length; i++){
            // order[i]가 지금 목표 
            // 현재 위치에서 앞뒤로 이동이 가능한데
            // 앞으로 가는 건 계속해서 갈 수 있음 
            // 그런데 뒤로 가는 건 1회만 가능 (이때, set에 포함되어 있는 숫자는 예외)
            if(order[i] >=location){
                location = order[i];
                answer++;
                set.add(order[i]);
            }else{
                while(set.contains(location-1)){
                    location--;
                }
                if(location-1 == order[i]){
                    location--;
                    answer++;
                    set.add(location);
                }else{
                    break;
                }
            }
        }
        return answer;
    }
}
// 1 2 3 4 5