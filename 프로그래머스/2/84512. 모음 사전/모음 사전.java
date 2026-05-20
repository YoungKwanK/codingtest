import java.util.*;
class Solution {
    public int solution(String word) {
        int answer = 0;
        char[] a = new char[]{'A', 'E', 'I', 'O', 'U'};
        
        // 단어 자릿수만큼 반복
        for(int i=0; i<word.length(); i++){
            
            // 자릿수의 문자 뽑기
            char c = word.charAt(i);
            
            // 문자와 'A, E, I, O, U' 중 어느 것인 지 찾기
            for(int j=0; j<5; j++){
                if(c==a[j]){
                    answer+= j*(int) ((Math.pow(5, 5 - i) - 1) / 4);
                } 
            }
            
            // 앞에서 이 전 문자까지의 합이므로 +1 해주기
            answer++;
        }
        return answer;
    }
}