import java.util.*;
class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        int[] answer = {};
        List<Integer> answerList = new ArrayList<>();
        
        // 큐에 작업, 속도 넣기
        Queue<Integer> progress = new ArrayDeque<>();
        Queue<Integer> speed = new ArrayDeque<>();
        for(int temp : progresses){
            progress.add(temp);
        }
        
        for(int temp : speeds){
            speed.add(temp);
        }
        
        while(!progress.isEmpty()){
            int count=0;
            while(!progress.isEmpty() && progress.peek()>=100){
                progress.poll();
                speed.poll();
                count++;
            }
            if(count>0) answerList.add(count);
            if(progress.isEmpty()) break;
            for(int i=0; i<progress.size(); i++){
                int s = speed.poll();
                progress.add(progress.poll()+s);
                speed.add(s);
            }
        }
        
        answer = answerList.stream()
            .mapToInt(Integer::intValue)
            .toArray();
        return answer;
    }
}