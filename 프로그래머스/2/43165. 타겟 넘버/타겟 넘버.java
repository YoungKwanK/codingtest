import java.util.*;
class Solution {
    int answer=0;
    public int solution(int[] numbers, int target) {
        int sum = 0;
        int idx=0;
        dfs(numbers, target, sum + numbers[idx], idx+1);
        dfs(numbers, target, sum - numbers[idx], idx+1);
        
        return answer;
    }
    public void dfs(int[] numbers, int target, int sum, int idx){
        if(idx==numbers.length){
            if(sum==target) answer++;
            return;
        } 
        dfs(numbers, target, sum + numbers[idx], idx+1);
        dfs(numbers, target, sum - numbers[idx], idx+1);
    }
}