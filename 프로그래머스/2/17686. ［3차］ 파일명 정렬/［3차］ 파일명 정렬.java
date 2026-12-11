import java.util.*;

class Solution {
    public String[] solution(String[] files) {
        String[] answer = new String[files.length];;
        
        file[] arr = new file[files.length];
        
        for(int i=0; i<files.length; i++){
            arr[i] = new file(files[i], i);
        }
        
        Arrays.sort(arr);
        
        for(int i=0; i<arr.length; i++){
            answer[i] = arr[i].original;
        }
        
        return answer;
    }
}

class file implements Comparable<file>{
    String original;
    String head;
    int number;
    String tail;
    int no;
    
    public file(String original, int no){
        String[] split = seperate(original);
        this.original = original;
        this.head = split[0].toUpperCase();
        this.number = Integer.parseInt(split[1]);
        this.tail = split[2];
        this.no = no;
    }
    
    public String[] seperate(String original){
        boolean[] arr = new boolean[original.length()];
        for(int i=0; i<arr.length; i++){
            if(Character.isDigit(original.charAt(i))){
                arr[i] = true;
            }else{
                arr[i] = false;
            }
        }
        int idx1 = -1, idx2 = -1;
        for(int i=0; i<arr.length; i++){
            if(arr[i]){
                idx1 = i;
                break;
            }
        }
        for(int i=idx1+1; i<arr.length; i++){
            if(!arr[i]){
                idx2 = i;
                break;
            }
        }
        
        if(idx2==-1){
            idx2 = arr.length;
        }
        String[] ans = new String[3];
        ans[0] = original.substring(0,idx1);
        ans[1] = original.substring(idx1, idx2);
        ans[2] = original.substring(idx2);
        return ans;
    }
    
    public int compareTo(file o){
        if(!this.head.equals(o.head)){
            return this.head.compareTo(o.head);
        }
        if(this.number != o.number){
            return Integer.compare(this.number, o.number);
        }
        return Integer.compare(this.no, o.no);
    }
}
