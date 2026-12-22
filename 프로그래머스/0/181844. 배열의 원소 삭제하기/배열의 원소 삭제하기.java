class Solution {
    public int[] solution(int[] arr, int[] delete_list) {
        int index = arr.length;
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < delete_list.length; j++) {
                if(arr[i] == delete_list[j]) {
                    index--;
                }
            }
        }
        
        int[] answer = new int[index];
        int idx2 = 0;
        
        
        // 무조건 대입하지 말고, boolean 이용해서 거르기.
        for(int i = 0; i < arr.length; i++) {
            boolean isDelete = false;
            for(int j = 0; j < delete_list.length; j++) {
                if(arr[i] == delete_list[j]) {
                    isDelete = true;
                    break;
                }
            }
            if(isDelete == false) {
                    answer[idx2] = arr[i];
                    idx2++;
            } 
        }
        
        return answer;
    }
}