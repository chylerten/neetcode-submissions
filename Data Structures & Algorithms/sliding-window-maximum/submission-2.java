class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<int[]> queue = new PriorityQueue<>((a1, a2) -> a2[0] - a1[0]);
        int[] output = new int[nums.length - k + 1];
        int j = 0;
        for(int i = 0; i <= nums.length - k; i++){
            while(j < i + k){
                int[] curr = new int[2];
                curr[0] = nums[j];
                curr[1] = j;
                queue.add(curr);
                j++;
            }
            output[i] = queue.peek()[0];
            while(queue.peek() != null && queue.peek()[1] < i + 1){
                queue.poll();
            }
        }
        return output;
    }
}
