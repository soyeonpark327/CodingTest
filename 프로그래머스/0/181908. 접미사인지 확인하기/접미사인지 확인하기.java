class Solution {
    public int solution(String my_string, String is_suffix) {
        int answer = 0;
        String myStr = "";
        for(int i = 0; i < my_string.length(); i++) {
                myStr = my_string.substring(i, my_string.length());
                if(myStr.equals(is_suffix)) {
                    answer = 1;
                }
        }
        return answer;
    }
}