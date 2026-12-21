class Solution {
    public int solution(int num, int k) {
        int answer = -1;
        
        // int -> String
        // 1. String.valueOf()
        // 2. Integer.toString()
        // 3. (숫자) + " "
        String str = String.valueOf(num);
        String kk = String.valueOf(k); 
        
        if(str.contains(kk)) {
            for(int i = 0; i < str.length(); i++) {
                char c = kk.charAt(0);
                if(str.charAt(i) == c) { // char는 ==으로 비교
                    answer = i + 1;
                    break;
                }
            }
        }
        
        return answer;
    }
}