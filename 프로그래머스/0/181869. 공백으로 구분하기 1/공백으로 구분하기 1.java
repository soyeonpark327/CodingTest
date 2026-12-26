class Solution {
    public String[] solution(String my_string) {
        // split()의 반환값은 자르고 난 "배열" 형태이므로 while문을 쓰거나 새 배열의 크기를 알 필요가 없음.
        String[] answer = my_string.trim().split(" ");;
        
        return answer;
    }
}