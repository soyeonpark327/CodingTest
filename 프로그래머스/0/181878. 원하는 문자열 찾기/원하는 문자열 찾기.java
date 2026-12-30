class Solution {
    public int solution(String myString, String pat) {
        int answer = 0;
        
        // 1. 두 String 안의 문자열을 모두 소문자화 (str.toLowerCase())
        
        // toLowerCase()는 대입은 아니고 소문자를 반환하기에 변수에 넣기!!(꼭)
        myString = myString.toLowerCase(); 
        pat = pat.toLowerCase();
        
        // 2. myString.contains(pat)으로 포함 여부
        if(myString.contains(pat)) {
            answer = 1;
        }
        
        return answer;
    }
}