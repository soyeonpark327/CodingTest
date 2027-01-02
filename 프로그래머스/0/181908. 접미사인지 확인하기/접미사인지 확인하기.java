class Solution {
    public int solution(String my_string, String is_suffix) {
        int answer = 0;
        String myStr = ""; // 접미사를 담을 문자열
        for(int i = 0; i < my_string.length(); i++) {
                myStr = my_string.substring(i, my_string.length()); 
            // substring(첫, 끝) 중 끝값은 -1된 값까지만 해당된다.
                if(myStr.equals(is_suffix)) {
                    answer = 1;
                }
        }
        return answer;
    }
}