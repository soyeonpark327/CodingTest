class Solution {
    public int[] solution(int[] arr) {
        int index = 0;
        
        for(int i = 0; i < arr.length; i++) {
            index += arr[i];
        }
        
        int[] answer = new int[index];
        
        int tr = 0;
        int count = 0; 
        
        for(int i = 0; i < arr.length; i++) {
            count = 0;
            while(count < arr[i]){
                answer[tr++] += arr[i];
                count++;
            }
        }
        
        return answer;
    }
}