import java.util.*;

class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        int[] answer = new int[id_list.length];
        
        // 신고한 사람, 신고당한 사람 별 map 만들기
        Map<String, Set<String>> start = new HashMap<>();
        Map<String, Set<String>> end = new HashMap<>();
        for(String id : id_list){
            start.put(id, new HashSet<>());
            end.put(id, new HashSet<>());
        }
        
        // 신고한 ID로 map 채우기
        for(String temp : report){
            String[] id = temp.split(" ");
            start.get(id[0]).add(id[1]);
            end.get(id[1]).add(id[0]);
        }
        
        // k이상 신고먹은 id리스트 만들기
        List<String> k_list = new ArrayList<>();
        for(String id : id_list){
            if(end.get(id).size()>=k) k_list.add(id);
        }
        
        // 결과 출력
        for(int i=0; i<id_list.length; i++){
            int count=0;
            for(String id : k_list){
                if(start.get(id_list[i]).contains(id)) count++;
            }
            answer[i]=count;
        }
        return answer;
    }
}