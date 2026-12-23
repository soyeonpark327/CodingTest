class Solution {
    public long solution(String numbers) {
        // String 숫자별로 배열
        String[] words = {"zero", "one", "two", "three", "four",
                         "five", "six", "seven", "eight", "nine"};
        
        for(int i = 0; i < words.length; i++) {
            numbers = numbers.replace(words[i], String.valueOf(i)); // 바꿀 것도 문자열이어야 함.
        }
        
        long answer = Long.valueOf(numbers);
        
        return answer;
    }
}