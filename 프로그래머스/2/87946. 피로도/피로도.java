import java.util.*;
class Solution {
    int answer = 0;
    public int solution(int k, int[][] dungeons) {
        
        // 완전 탐색 - dfs + 백트래킹
        
        // 모든 시작 지점
        for(int i=0; i<dungeons.length; i++){
            int tempK;
            int tempAnswer = 0;
            boolean[] visited = new boolean[dungeons.length]; 
            if(dungeons[i][0]<=k){
                tempK = k-dungeons[i][1];
                tempAnswer++;
                visited[i]=true;
                dfs(tempK, tempAnswer, dungeons, visited);
            }
        }
        
        return answer;
    }
    public void dfs(int tempK, int tempAnswer, int[][] dungeons, boolean[] visited){
        answer = Math.max(answer, tempAnswer);
        for(int i=0; i<dungeons.length; i++){
            if(!visited[i] && tempK>=dungeons[i][0]){
                visited[i]=true;
                dfs(tempK-dungeons[i][1], tempAnswer+1, dungeons, visited);
                visited[i]=false;
            }
        }
    }
}