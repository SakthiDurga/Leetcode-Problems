class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0, max_count = 0, max_length = 0;
        for(int right = 0; right < s.length(); right++){
            int current_char = s.charAt(right);
            freq[current_char - 'A']++;
            max_count = Math.max(max_count, freq[current_char - 'A']);
            int window_size = right - left + 1;
            if(window_size - max_count > k){
                int start_char = s.charAt(left);
                freq[start_char - 'A']--;
                left++;
            }
            max_length = Math.max(max_length, right - left + 1);
        }
        return max_length;
    }
}
