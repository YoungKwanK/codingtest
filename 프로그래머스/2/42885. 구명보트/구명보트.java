import java.util.*;
class Solution {
    public int solution(int[] people, int limit) {
        int answer = 0;
        
        // 정렬 후 무거운 쪽에서 한명 가벼운 쪽에서 한명
        
        Arrays.sort(people);
        int right = people.length-1;
        int left = 0;
        while(left<=right){
            if(people[left]+people[right]<=limit){
                answer++;
                left++;
                right--;
            }
            else{
                answer++;
                right--;
            }
        }
        
        return answer;
    }
}