class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque();
        for(int i = 0; i < tokens.length; i++){
            String current = tokens[i];
            char operator = current.charAt(0);
            if(current.length() == 1 && (operator == '+' || operator == '-' || operator == '*' || operator == '/')){
                int num2 = stack.pop();
                int num1 = stack.pop();
                if(operator == '+'){
                    stack.push(num1 + num2);
                }
                else if(operator == '-'){
                    stack.push(num1 - num2);
                }
                else if(operator == '*'){
                    stack.push(num1 * num2);
                }
                else{
                    stack.push(num1 / num2);
                }
            }
            else{
                stack.push(Integer.parseInt(current));
            }
        }
        return stack.pop();
    }
}
