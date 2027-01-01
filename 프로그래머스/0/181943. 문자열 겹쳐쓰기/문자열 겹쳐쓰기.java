class Solution {
    public String solution(String my_string, String overwrite_string, int s) {
        StringBuilder sb = new StringBuilder(my_string);
        // 구간 문자열 교체 
        // StringBuilder.replace(int start, int end, String str)
        // -> start부터 end - 1 인덱스까지를 새 문자열로 바꿈
        sb.replace(s, s + overwrite_string.length(), overwrite_string);
        String answer = sb.toString(); 
        // StringBuiler와 String의 데이터형은 다름. (형 변환)
        return answer;
    }
}