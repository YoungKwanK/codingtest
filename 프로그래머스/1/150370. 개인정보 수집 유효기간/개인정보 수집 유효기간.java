import java.util.*;

class Solution {
    public int[] solution(String today, String[] terms, String[] privacies)     {
        int[] answer = {};
        List<Integer> answerList = new ArrayList<>();
        
        int intToday = toDays(today);
        
        Map<String, Integer> m = new HashMap<>();
        for(String term : terms){
            String[] temp = term.split(" ");
            m.put(temp[0], Integer.parseInt(temp[1])*28);
        }
        
        for(int i=0; i<privacies.length; i++){
            String[] temp = privacies[i].split(" ");
            if(intToday>=toDays(temp[0])+m.get(temp[1])) answerList.add(i+1);
        }
        
        answer = answerList.stream()
            .mapToInt(Integer::intValue)
            .toArray();
        return answer;
    }
    
    private int toDays(String days){
        String[] splitDay = days.split("\\.");
        int year = Integer.parseInt(splitDay[0]);
        int month = Integer.parseInt(splitDay[1]);
        int day = Integer.parseInt(splitDay[2]);
        
        return year*12*28 + month*28 + day;
    }
}