class Solution {
    public String minWindow(String s, String t) {
        int[] arr = new int[128];
        char[] s_arr = s.toCharArray();
        char[] t_arr = t.toCharArray();
        for(char cur: t_arr){
            arr[cur]++;
        }
        int minLen = Integer.MAX_VALUE;
        String ans = "";
        int left = 0, right = 0, counter = 0;
        while(right < s_arr.length){
            char rightChar = s_arr[right];
            if(--arr[rightChar] >= 0){
                counter++;
            }
            while(counter == t_arr.length){
                int currWindow = right - left + 1;
                if(currWindow < minLen){
                    minLen = currWindow;
                    ans = s.substring(left, right + 1);
                }
                char leftChar = s_arr[left];
                if(++arr[leftChar] > 0){
                    counter--;
                }
                left++;
            }
            right++;
        }
        return ans;
    }
}
