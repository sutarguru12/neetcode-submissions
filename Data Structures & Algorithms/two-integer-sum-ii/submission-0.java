class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0;
        int r = numbers.length - 1;

        while(l < r){
            int currsum = numbers[l] + numbers[r];
            if(currsum == target){
                return new int[] {l+1, r+1};
            }else if(currsum < target) l++;
            else{ r--; }
        }
        return new int[] {0, 0};
    }
}
