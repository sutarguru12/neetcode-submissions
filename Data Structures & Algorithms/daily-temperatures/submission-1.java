class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int[] ans = new int[temperatures.length];

        for(int i = 0; i < temperatures.length; i++){
            while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]){
                int diff = i - stack.peek();
                ans[stack.peek()] = diff;
                stack.pop();
            }
            stack.push(i);
        }

        return ans;
    }
}
