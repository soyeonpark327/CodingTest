class Solution {
    public int[] solution(int n, int k) {
        int[] answer = new int[n / k];
        
            // int i = 0;
            // int n2 = 1;
            // while(n2 <= n) {
            //     if(n2 % k == 0) {
            //         answer[i++] = n2;
            //     }
            //     n2++;
            //     if(i >= answer.length)
            //         break;
            // }
        
        for(int i = 0, n2 = 1; n2 <= n; n2++) {
            if(n2 % k == 0) {
                answer[i++] = n2;
            }
        }
        
        return answer;
    }
}