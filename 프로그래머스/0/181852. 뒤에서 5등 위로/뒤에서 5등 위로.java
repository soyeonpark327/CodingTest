import java.util.Arrays;

class Solution {
    public int[] solution(int[] num_list) {
        // 배열 정렬 Arrays.sort(변수명);
        Arrays.sort(num_list);
        
        // answer 배열의 크기와 index의 시작값을 num_list.length에 맞춰 유동적으로 짜야 함.
        int[] answer = new int[num_list.length - 5];
        int index = num_list.length - 6; // 인덱스가 길이보다 1씩 작은 값임 (0부터 세기 때문)
        // int index = answer.length - 1; 도 가능.
        
        for(int i = (num_list.length - 1); i >= 5; i--) {
            answer[index--] = num_list[i];
        }
        
        return answer;
    }
}