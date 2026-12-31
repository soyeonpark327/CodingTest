import java.util.Arrays;

class Solution {
    public String[] solution(String my_string) {
        String[] answer = new String[my_string.length()];
        
        for(int i = 0; i < my_string.length(); i++) {
            // String.substring(start): start부터 끝까지 자름
            // String.substring(start, end): start 이상, end 미만 (end - start 글자만큼 추출)
            answer[i] = my_string.substring(i);
        }
        Arrays.sort(answer);
        
        // Arrays.sort() 사용하여 오름차순(사전순) 정렬
        return answer;
    }
}