class Solution {
    public String removeKdigits(String num, int k) {
        int n = num.length();
        Stack<Character> stack = new Stack();
        for(int i=0; i<n; i++){
            char current = num.charAt(i);
            while(!stack.isEmpty() && k > 0 && (stack.peek() - '0') > (current - '0')){
                stack.pop();
                k--;
            }
            stack.push(current);
        }
        while(!stack.isEmpty() && k>0){
            stack.pop();
            k--;
        }
        if(stack.isEmpty()) return "0";
        StringBuilder res = new StringBuilder();
        while(!stack.isEmpty()){
            res.append(stack.pop());
        }
        while(res.length() > 0 && res.charAt(res.length() - 1) == '0'){
            res.deleteCharAt(res.length() - 1);
        }
        res.reverse();
        if(res.length() == 0) return "0";
        return res.toString();
    }
}
