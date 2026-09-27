class Solution {
    public String reverseParentheses(String s) {
        java.util.Stack<StringBuilder> stack = new java.util.Stack<>();
        StringBuilder res = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            
            if (c == '(') {
             
                stack.push(res);
                res = new StringBuilder();
            } else if (c == ')') {
               
                res.reverse();
                StringBuilder prev = stack.pop();
                prev.append(res);
                res = prev;
            } else {
                
                res.append(c);
            }
        }
        
        return res.toString();
    }
}
