import java.util.*;

class Solution {
    public int[] solution(int[] fees, String[] records) {
        
        Record[] list = new Record[records.length];
        
        for(int i=0; i<records.length; i++){
            String[] split = records[i].split(" ");
            String[] time = split[0].split(":");
            int min = Integer.parseInt(time[0])*60+Integer.parseInt(time[1]);
            
            list[i] = new Record(split[1],min);
        }
        
        Arrays.sort(list);
        
        Map<String, Integer> map = new TreeMap();
        
        for(int i=0; i<list.length; ){
            int now = i;
            int next = i+1;
            int sum = 0;
            while(next<list.length && list[i].no.equals(list[now].no) && list[now].no.equals(list[next].no)){
                sum += list[next].time - list[now].time;
                now+=2;
                next+=2;
            }
            if(now<list.length && list[i].no.equals(list[now].no)){
                sum += 23*60+59-list[now].time;
                now++;
            }
            map.put(list[i].no, cal(sum, fees));
            i = now;
        }
        
        int[] ans = new int[map.size()];
        int idx = 0;
        for(Integer fee : map.values()){
            ans[idx++] = fee;
        }
        
        return ans;
    }

    public int cal(int time, int[] fees){
        if(time <=fees[0]){
            return fees[1];
        }
        int rest = time-fees[0];
        if(rest%fees[2] != 0){
            return fees[1]+fees[3]*(rest/fees[2]+1);
        }else{
            return fees[1]+fees[3]*(rest/fees[2]);
        }
    }
}

class Record implements Comparable<Record>{
    String no;
    int time;
    
    public Record(String no, int time){
        this.no = no;
        this.time = time;
    }
    
    public int compareTo(Record o){
        if(this.no != o.no){
            return this.no.compareTo(o.no);
        }
        return Integer.compare(this.time, o.time);
    }
}