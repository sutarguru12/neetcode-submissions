class Solution {
    public int maxArea(int[] heights) {
        int maxWater = 0;
        int l = 0;
        int r = heights.length - 1;

        while(l < r){
            int minHeight = Math.min(heights[l], heights[r]);
            int currWater = minHeight * (r - l);

            maxWater = Math.max(currWater, maxWater);
            if(heights[r] < heights[l]){
                r--;
            }else{
                l++;
            }
        }
        return maxWater;
    }
}
