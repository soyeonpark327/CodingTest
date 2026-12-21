class Solution {
    public int solution(int[] num_list) {
        int hol = 0;
        int zzak = 0;
        int answer = 0;
        
        for(int i = 0; i < num_list.length; i+=2) {
            hol += num_list[i];
        }
        
        for(int i = 1; i < num_list.length; i+=2) {
            zzak += num_list[i];
        }
        
        if(hol > zzak) {
            answer = hol;
        } else if(hol < zzak) {
            answer = zzak;
        } else if(hol == zzak) {
            answer = hol;
        }
        
        return answer;
    }
}