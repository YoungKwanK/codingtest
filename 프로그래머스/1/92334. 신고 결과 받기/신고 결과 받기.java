import java.util.*;
class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        int[] answer = new int[id_list.length];
        
        // id_list만큼 신고한 사람 당한 사람 map 구현
        Map<String, Set> start_id = new HashMap<>();
        Map<String, Set> end_id = new HashMap<>();
        
        for(String id : id_list){
            start_id.put(id, new HashSet<>());
            end_id.put(id, new HashSet<>());
        }
        
        // report를 보고 신고 건수 구분
        for(String people : report){
            String[] temp = people.split(" ");
            start_id.get(temp[0]).add(temp[1]);
            end_id.get(temp[1]).add(temp[0]);
        }
        
        // 신고한 사람의 수가 k가 넘을 시
        List<String> target = new ArrayList<>();
        for(String people : id_list){
            if(end_id.get(people).size()>=k) target.add(people);
        }
        
        // 결과 
        for(int i=0; i<id_list.length; i++){
            for(String people : target){
                if(start_id.get(id_list[i]).contains(people)) answer[i]++;
            }
        }
        
        
        return answer;
    }
}