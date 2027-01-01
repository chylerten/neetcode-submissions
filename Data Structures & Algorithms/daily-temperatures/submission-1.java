class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Deque<int[]> stack = new ArrayDeque();
        for(int i = temperatures.length - 1; i >= 0; i--){
            int[] data = new int[2];
            data[0] = temperatures[i];
            data[1] = i;
            if(stack.isEmpty()){
                result[i] = 0;
                
            }
            else{
                while(!stack.isEmpty() && data[0] >= stack.peek()[0]){
                    stack.pop();
                }
                if(!stack.isEmpty()){
                    result[i] = stack.peek()[1] - i;
                }
                else{
                    result[i] = 0;
                }
            }
            stack.push(data);
        }
        return result;
    }
}
