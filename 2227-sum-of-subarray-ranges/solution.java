class Solution {
    public long subArrayRanges(int[] nums) {
        return sumSubarraysMax(nums) - sumSubarraysMin(nums);
    }
    public long sumSubarraysMin(int[] arr){
        int n = arr.length;
        int mod = 1_000_000_007;
        int[] pse = findPSE(arr, n);
        int[] nse = findNSE(arr, n);
        long totalCount = 0;
        for(int i=0; i<n; i++){
            long leftCount = i - pse[i];
            long rightCount = nse[i]  - i;
            long contribution = (leftCount * rightCount) * arr[i];
            totalCount = (totalCount + contribution);
        }
        return totalCount;
    }
    public long sumSubarraysMax(int[] arr){
        int n = arr.length;
        int mod = 1_000_000_007;
        int[] pge = findPGE(arr, n);
        int[] nge = findNGE(arr, n);
        long totalCount = 0;
        for(int i=0; i<n; i++){
            long leftCount = i - pge[i];
            long rightCount = nge[i]  - i;
            long contribution = (leftCount * rightCount) * arr[i];
            totalCount = (totalCount + contribution);
        }
        return totalCount;
    }
    public int[] findPGE(int[] arr, int n){
        int[] pge = new int[n];
        Stack<Integer> stack = new Stack();
        for(int i=0; i<n; i++){
            while(!stack.isEmpty() && arr[stack.peek()] < arr[i]){
                stack.pop();
            }
            pge[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        return pge;
    }
    public int[] findNGE(int[] arr, int n){
        int[] nge = new int[n];
        Stack<Integer> stack = new Stack();
        for(int i=n-1; i>=0; i--){
            while(!stack.isEmpty() && arr[stack.peek()] <= arr[i]){
                stack.pop();
            }
            nge[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        return nge;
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
        int[] nse = new int[n];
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
