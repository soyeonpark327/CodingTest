class Solution {
    public int solution(int[][] arr) {
        int answer = 1; // 1로 초기값 설정
        
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[i].length; j++) {
                if(arr[i][j] != arr[j][i]) { // 다를 때
                    answer = 0; 
                    return answer; // 여기서 리턴하고 끝내기
                }
            }
        }
        
        return answer; // 같으면 여기서 리턴
    }
}