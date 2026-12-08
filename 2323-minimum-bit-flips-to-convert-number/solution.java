class Solution {
    public int minBitFlips(int start, int goal) {
        int count = 0;
        int xor = start^goal;
        while(xor >0){
            if(xor % 2 == 1){
                count++;
            }
            xor = xor / 2;
        }
        return count;
    }
}
