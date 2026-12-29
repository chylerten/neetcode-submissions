class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque(); 
        for(int i = 0; i < s.length(); i++){
            char curr = s.charAt(i);
            if(curr == '(' || curr == '[' || curr == '{'){
                stack.push(curr);
            }
            else if(curr == ')' || curr == ']' || curr == '}'){
                if(stack.isEmpty()){
                    return false;
                }
                if(curr == ')' && stack.peek() == '('){
                    stack.pop();
                }
                else if(curr == ']' && stack.peek() == '['){
                    stack.pop();
                }
                else if(curr == '}' && stack.peek() == '{'){
                    stack.pop();
                }
                else{
                    return false;
                }
            }
        }
        if(stack.isEmpty()){
            return true;
        }
        return false;
    }
}
