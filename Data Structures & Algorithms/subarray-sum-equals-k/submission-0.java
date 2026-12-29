class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int currsum = 0;
        for(int num : nums){
            currsum += num;
            int diff = currsum - k;
            if(map.containsKey(diff)){
                count += map.get(diff);
            }
            map.put(currsum, map.getOrDefault(currsum, 0) + 1);
        }
        return count;
    }
}