class Solution {
    public int solution(String[] babbling) {
        int answer = 0;
        
        for(int i = 0; i < babbling.length; i++) {
            babbling[i] = babbling[i].replace("aya", " ");
            babbling[i] = babbling[i].replace("ye", " ");
            babbling[i] = babbling[i].replace("woo", " ");
            babbling[i] = babbling[i].replace("ma", " ");
        }
        
        // 문자열.replace(찾을 글자, 바꿀 글자)
        // 문자열.isBlank(): 비었거나 공백 뿐인가?
        // 문자열.trim(): 앞뒤 공백 자름
        for(int i = 0; i < babbling.length; i++) {
            if(babbling[i].isBlank()) {
                answer++;
            }
        }
        
        
        return answer;
    }
}