import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        String answer = "";
        
        Map<String, Integer> maraton = new HashMap<>();
        
        for(String p : participant){
            maraton.put(p, maraton.getOrDefault(p, 0)+1);
        }
        
        for(String c : completion){
            maraton.put(c, maraton.get(c)-1);
        }
        
        for(String m : maraton.keySet()){
            if(maraton.get(m)!=0){
                answer+=m;
            }
        }
        return answer;
    }
}