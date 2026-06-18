import java.util.*;
class Solution {
    public int solution(int[] priorities, int location) {
        int answer = 0;
        
        // q에다 인덱스랑, 값 넣고 빼기
        Queue<int[]> q = new LinkedList<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>((o1, o2)->o2-o1);
        
        for(int i=0; i<priorities.length; i++){
            pq.add(priorities[i]);
            int[] temp = new int[2];
            temp[0] = priorities[i];
            temp[1] = i;
            q.add(temp);
        }
        
        
        while(true){
            int[] temp = q.poll();
            if(pq.peek()>temp[0]){
                q.add(temp);
            }else{
                answer++;
                if(temp[1]==location) break;
                else{
                    pq.poll();
                }
            }
        }
        return answer;
    }
}