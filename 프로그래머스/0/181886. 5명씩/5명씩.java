class Solution {
    public String[] solution(String[] names) {
        int realIdx = 0;
        
        for(int i = 0; i < names.length; i++) {
            if(i % 5 == 0) {
                realIdx++;
            }
        }
        
        String[] answer = new String[realIdx];
        int answerIdx = 1;
        
        answer[0] = names[0];
        
        for(int i = 1; i < names.length; i++) {
            if(i % 5 == 0) {
                answer[answerIdx++] = names[i];
            }
        }
        
        return answer;
    }
}