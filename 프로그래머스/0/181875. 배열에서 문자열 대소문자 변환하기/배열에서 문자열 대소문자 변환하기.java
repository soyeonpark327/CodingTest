class Solution {
    public String[] solution(String[] strArr) {
        String[] answer = new String[strArr.length];
        String keeper = "";
        
        for(int i = 0; i < strArr.length; i++) {
            keeper = "";
            if(i % 2 == 1) { // 홀수 (대문자)
                for(int j = 0; j < strArr[i].length(); j++) {
                    if(strArr[i].charAt(j) >= 97 && strArr[i].charAt(j) <= 122) { // 소문자라면?
                        // char to String => c + ""
                        keeper += (char)(strArr[i].charAt(j) - 32) + "";
                    } else {
                        keeper += strArr[i].charAt(j);
                    }
                }
            } else { // 짝수 (소문자)
                for(int j = 0; j < strArr[i].length(); j++) {
                    if(strArr[i].charAt(j) >= 65 && strArr[i].charAt(j) <= 90) { // 대문자라면?
                        keeper += (char)(strArr[i].charAt(j) + 32) + "";
                    } else {
                        keeper += strArr[i].charAt(j);
                    }
                }
            }
            answer[i] = keeper;
        }
        
        return answer;
    }
}