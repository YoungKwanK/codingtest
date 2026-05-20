import java.util.*;

class Solution {
    List<List<Integer>> adj;

    public int solution(int n, int[][] wires) {
        int minDiff = n;

        // 1. 인접 리스트 초기화
        adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        for (int[] wire : wires) {
            adj.get(wire[0]).add(wire[1]);
            adj.get(wire[1]).add(wire[0]);
        }

        // 2. 간선을 하나씩 끊으며 탐색
        for (int[] wire : wires) {
            int v1 = wire[0];
            int v2 = wire[1];

            // v1에서 시작하여 v2로 가는 경로를 차단하고 탐색
            int count = dfs(v1, v2, new boolean[n + 1]);
            
            // 3. 두 네트워크의 차이 계산
            int diff = Math.abs(count - (n - count));
            minDiff = Math.min(minDiff, diff);
        }

        return minDiff;
    }

    private int dfs(int curr, int skip, boolean[] visited) {
        visited[curr] = true;
        int count = 1; // 현재 노드 포함

        for (int next : adj.get(curr)) {
            // 끊어진 간선(skip)은 건너뛰고, 방문하지 않은 노드만 탐색
            if (next != skip && !visited[next]) {
                count += dfs(next, skip, visited);
            }
        }
        return count;
    }
}