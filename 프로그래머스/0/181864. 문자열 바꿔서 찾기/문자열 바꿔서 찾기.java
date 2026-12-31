class Solution {
    public int solution(String myString, String pat) {
        // 꿀팁) 임시 문자 X 사용하여 풀기!!
        String newStr = myString.replace("A", "X");
        newStr = newStr.replace("B", "A");
        newStr = newStr.replace("X", "B");
        
        int answer = 0;
        
        if(newStr.contains(pat)) {
            answer = 1;
        }
        
        return answer;
    }
}