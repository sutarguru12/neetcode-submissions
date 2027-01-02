class Solution {
    public int largestRectangleArea(int[] heights) {
        ArrayDeque<Integer> stack = new  ArrayDeque<>();
        int maxRect = 0;

        for(int i = 0; i <= heights.length; i++){
            int currHeight = i == heights.length ? 0: heights[i];

            while(!stack.isEmpty() && currHeight < heights[stack.peek()]){
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() -1;
                maxRect = Math.max(height*width, maxRect);
            }
            stack.push(i);
        }

        return maxRect;
    }
}
