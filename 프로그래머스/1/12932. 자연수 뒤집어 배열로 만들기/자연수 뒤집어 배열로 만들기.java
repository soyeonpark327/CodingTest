class Solution {
    public int[] solution(long n) {
        String strN = String.valueOf(n);
        String backward = "";
        int index = 0;
        
        for(int i = strN.length() - 1; i >= 0; i--) { // 큰 곳 -> 작은 곳으로 이동. i--
            backward += strN.charAt(i);
            index++;
        }
        
        int[] answer = new int[index];
        
        for(int i = 0; i < strN.length(); i++) {
            answer[i] = backward.charAt(i) - '0'; 
            // char to int:  c - '0'
        }
        
        return answer;
    }
}