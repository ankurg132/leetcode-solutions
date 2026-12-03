class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack();
        for(String str: tokens){
            if(str.equals("+") || str.equals("-") || str.equals("/")|| str.equals("*")){
                int second = stack.pop();
                int first = stack.pop();
                int result;
                if(str.equals("+")){
                    result = first + second;
                } 
                else if(str.equals("-")){
                    result = first - second;
                }
                else if(str.equals("/")){
                    result = first / second;
                } 
                else{
                    result = first * second;
                }
                stack.push(result);
            }else{
                stack.push(Integer.parseInt(str));
            }
        }
        return stack.peek();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna