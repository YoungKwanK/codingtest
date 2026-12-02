import java.util.*;

class Solution {
    public int[] solution(int[] array, int[][] commands) {
        int[] answer = new int[commands.length];
        
        int T = 0;
        
        // 모든 케이스에 대해
        while(T<commands.length){
            List<Integer> li = new ArrayList<>();
            // 한 케이스에서 i부터 j까지 뽑아내기
            for(int i=0; i<array.length; i++){
                if(i>commands[T][1]-1) break;
                if(i>=commands[T][0]-1) li.add(array[i]);
            }
            // 정렬 후 k번째 수 뽑기
            li.sort((a1, a2)->a1-a2);
            answer[T]=li.get(commands[T][2]-1);
            T++;
        }
        return answer;
    }
}