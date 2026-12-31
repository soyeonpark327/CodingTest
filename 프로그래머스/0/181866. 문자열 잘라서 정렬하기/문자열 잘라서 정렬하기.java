import java.util.*;

class Solution {
    public String[] solution(String myString) {
        // 임시 문자열
        String[] temp = myString.split("x");
        
        ArrayList<String> list = new ArrayList<>();
        for(int i = 0; i < temp.length; i++) {
            if(!(temp[i].isEmpty())) {
                list.add(temp[i]);
            }
        }
        
        //list.toArray(new String[0]); -> 리스트를 String 배열로 변환 (new String[0]으로 타입 명시)
        String[] answer = list.toArray(new String[0]);
        Arrays.sort(answer);
        return answer;
    }
}