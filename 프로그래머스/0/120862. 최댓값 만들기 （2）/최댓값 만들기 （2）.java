class Solution {
    public int solution(int[] numbers) {
        int max = numbers[0] * numbers[1]; // 음수가 if로 들어갈 수 있으므로, max를 0으로 잡으면 안 된다.
        
        for(int i = 0; i < numbers.length; i++) {
            for(int j = i + 1; j < numbers.length; j++) {
                if(max <= numbers[i] * numbers[j]) {
                    max = numbers[i] * numbers[j];
                }
            }
        }
        
        return max;
    }
}