class Solution {
    public int trap(int[] height) {
        int l = 0; int r = height.length - 1;

        int lmax = height[l];
        int rmax = height[r];

        int ans = 0;

        while(l < r){
            if(lmax <= rmax){
                if((lmax - height[l]) >= 0){
                    ans += lmax - height[l];
                }
                
                l++;
            }else if(rmax < lmax){
                if((rmax - height[r]) >= 0){
                    ans += rmax - height[r];
                }
                r--;
            }
            rmax = Math.max(rmax, height[r]);
            lmax = Math.max(lmax, height[l]);
        }
        return ans;
    }
}
