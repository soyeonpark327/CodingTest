class Solution {
    public String[] solution(String my_string) {
        int index = 0; 
        for(int i = 0; i < my_string.trim().split("\\s+").length; i++) {
            index++;
        }
        
        String[] answer = new String[index];
        
        // .split() 메서드가 결과를 배열(String[])로 만들어 반환함.
        for(int i = 0; i < answer.length; i++) {
            answer[i] = my_string.trim().split("\\s+")[i];
        }
        
        return answer;
    }
}