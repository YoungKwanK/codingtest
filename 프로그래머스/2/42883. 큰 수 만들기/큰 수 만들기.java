import java.util.*;
class Solution {
    public String solution(String number, int k) {
        
        String answer = "";
        
        Deque<String> dq = new ArrayDeque<>();
        
        String[] numbers = number.split("");
        dq.add(numbers[0]);
        
        for(int i=1; i<numbers.length; i++){
            if(k==0) {
                dq.add(numbers[i]);
                continue;
            }
            
            while(!dq.isEmpty() && dq.peekLast().compareTo(numbers[i])<0 && k>0){
                dq.pollLast();
                k--;
            }
            dq.add(numbers[i]);
            
        }
        
        for(int i=0; i<k; i++){
            dq.pollLast();
        }
        
        while(!dq.isEmpty()){
            answer+=dq.poll();
        }
        
        return answer;
    }
}