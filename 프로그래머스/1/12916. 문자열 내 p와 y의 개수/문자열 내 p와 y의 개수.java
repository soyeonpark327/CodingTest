class Solution {
    boolean solution(String s) {
        boolean answer = true;
        int pCnt = 0;
        int yCnt = 0;
        
        String[] arr = s.split(""); // 한 글자 배열

        // String.equalsIgnoreCase(): 대소문자 구별 없이 비교
        for(int i = 0; i < arr.length; i++) {
            // arr[i]는 한 글자짜리 String 타입
            if(arr[i].equalsIgnoreCase("p")) {
                pCnt++;
            } if(arr[i].equalsIgnoreCase("y")) {
                yCnt++;
            }
        }
        
        if(pCnt != yCnt) {
            answer = false;
            return answer;
        } else {
            return answer;   
        }
    }
}