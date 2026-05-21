import java.util.*;

class Solution {
    List<String> answer = new ArrayList<>();
    
    public String[] solution(String[][] tickets) {
        // 1. 인접 리스트 생성 (PriorityQueue 대신 ArrayList 사용)
        Map<String, List<String>> graph = new HashMap<>();
        
        for (String[] ticket : tickets) {
            graph.putIfAbsent(ticket[0], new ArrayList<>());
            graph.get(ticket[0]).add(ticket[1]);
        }
        
        // 2. 알파벳 순서 탐색을 위해 처음에 딱 한 번만 각 리스트들을 정렬해둠
        for (String key : graph.keySet()) {
            Collections.sort(graph.get(key));
        }
        
        // 3. DFS 시작
        dfs(graph, "ICN", tickets.length + 1);
        
        return answer.toArray(new String[0]);
    }
    
    private boolean dfs(Map<String, List<String>> graph, String current, int targetSize) {
        answer.add(current);
        
        if (answer.size() == targetSize) {
            return true;
        }
        
        if (graph.containsKey(current)) {
            List<String> destinations = graph.get(current);
            
            // 리스트의 크기만큼 반복
            for (int i = 0; i < destinations.size(); i++) {
                // 1. 티켓 사용: i번째 티켓을 리스트에서 아예 빼버림
                String next = destinations.remove(i);
                
                // 2. 다음 경로로 깊이 탐색 (성공하면 즉시 종료)
                if (dfs(graph, next, targetSize)) return true;
                
                // 3. 백트래킹(핵심): 실패했다면, 뺐던 '바로 그 인덱스(i)'에 다시 넣어서 순서를 복구함
                destinations.add(i, next);
            }
        }
        
        // 경로 탐색 실패 시 현재 공항 제거
        answer.remove(answer.size() - 1);
        return false;
    }
}