import java.util.*;
class Solution {
    public int solution(int n, int[][] wires) {
        int answer = -1;
        
        // 맵 그리기
        List<List<Integer>> map = new ArrayList<>();
        for(int i=0; i<n+1; i++){
            map.add(new ArrayList<>());
        }
        for(int i=0; i<wires.length; i++){
            int start = wires[i][0];
            int end = wires[i][1];
            // 양방향 연결
            map.get(start).add(end);
            map.get(end).add(start);
        }
        
        // 송전탑 하나가 끊겼다고 가정
        int minDiff = n;
        
        for(int i=0; i<wires.length; i++){
            int skipS = wires[i][0];
            int skipE = wires[i][1];
            boolean[] visited = new boolean[n+1];
            int diff = 0;
            Queue<Integer> bfs = new LinkedList<>();
            // dfs 시작
            bfs.add(1);
            while(!bfs.isEmpty()){
                diff++;
                int s = bfs.poll();
                visited[s]=true;
                List<Integer> temp = map.get(s);
                for(int num : temp){
                    if(!visited[num]){
                        if((s==skipS && num == skipE) || (s==skipE && num == skipS)){
                            continue;
                        }
                        bfs.add(num);
                    }
                }
            }
            diff = Math.abs(diff-(n-diff));
            minDiff= Math.min(diff, minDiff);
            
        }
        
        return minDiff;
    }
}