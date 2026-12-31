class Solution {
    public String solution(String my_string, int n) {
        int leng = my_string.length();
        String answer = my_string.substring(leng - n);
        return answer;
    }
}