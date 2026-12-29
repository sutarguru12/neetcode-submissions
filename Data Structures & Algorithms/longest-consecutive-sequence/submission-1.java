class Solution {
    public int longestConsecutive(int[] nums) {
        int longestSeq = 0;

        HashSet<Integer> set = new HashSet<>();

        for(int num : nums){
            set.add(num);
        }

        for(int num : set){
            if(!set.contains(num - 1)){
                int currLength = 0;
                while(set.contains(num + currLength)){
                    currLength++;
                }
                longestSeq = Math.max(longestSeq, currLength);
            }
            
        }
        return longestSeq;
    }
}
