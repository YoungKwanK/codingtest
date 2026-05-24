import java.util.*;
class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        int answer = 0;
        
        Arrays.sort(lost);
        Arrays.sort(reserve);
        
        Set<Integer> l = new HashSet<>();
        Set<Integer> r = new HashSet<>();
        
        for(int num : lost){
            l.add(num);
        }
        
        for(int num : reserve){
            r.add(num);
        }
        
        for(int student: lost){
            if(r.contains(student)){
                r.remove(student);
                l.remove(student);
            }
        }
        
        for(int student: r){
            if(l.contains(student-1)){
                l.remove(student-1);
            }else if(l.contains(student+1)){
                l.remove(student+1);
            }
        }
        
        answer = n-l.size();
        return answer;
    }
}