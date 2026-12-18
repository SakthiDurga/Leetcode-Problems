class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int mod = 1_000_000_007;
        int[] pse = findPSE(arr, n);
        int[] nse = findNSE(arr, n);
        long totalCount = 0;
        for(int i=0; i<n; i++){
            long leftCount = i - pse[i];
            long rightCount = nse[i] - i;
            long contribution = ((leftCount * rightCount % mod) * arr[i]) % mod;
            totalCount = (totalCount + contribution) % mod;
        }
        return (int)totalCount;
    }
    public int[] findPSE(int[] arr, int n){
        int[] pse = new int[n];
        Stack<Integer> stack = new Stack();
        for(int i=0; i<n; i++){
            while(!stack.isEmpty() && arr[stack.peek()] > arr[i]){
                stack.pop();
            }
            pse[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        return pse;
    }
    public int[] findNSE(int[] arr, int n){
        int nse[] = new int[n];
        Stack<Integer> stack = new Stack();
        for(int i=n-1; i>=0; i--){
            while(!stack.isEmpty() && arr[stack.peek()] >= arr[i]){
                stack.pop();
            }
            nse[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        return nse;
    }
}
