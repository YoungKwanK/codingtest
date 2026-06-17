import java.util.*;
class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        // 완전탐색 - 경과 시간을 1씩 늘려주면서 다리에 올리기
        
        // 초깃값 세팅
        int time=0;
        Deque<Integer> waitQ = new ArrayDeque<>(); 
        for(int i=0; i<truck_weights.length; i++){
            waitQ.add(truck_weights[i]);
        }
        Deque<Integer> runningQ = new ArrayDeque<>(); 
        for(int i=0; i<bridge_length; i++){
            runningQ.add(0);
        }
        int runningWeight=0;
    
        while(!runningQ.isEmpty()){
            time++;
            runningWeight-=runningQ.poll();
            if(!waitQ.isEmpty() && runningWeight+waitQ.peek()<=weight){
                runningWeight+=waitQ.peek();
                runningQ.add(waitQ.poll());
            }else if(!waitQ.isEmpty()){
                runningQ.add(0);
            }
        }
        return time;
    }
}