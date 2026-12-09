class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i=0, j=0;
        int max = 0;
        HashSet<Character> hash_set = new HashSet();
        while(j < s.length()){
            if(!hash_set.contains(s.charAt(j))){
                hash_set.add(s.charAt(j));
                max = Math.max(max, hash_set.size());
                j++;
            } else{
                hash_set.remove(s.charAt(i));
                i++;
            }
        }
        return max;
    }
}
