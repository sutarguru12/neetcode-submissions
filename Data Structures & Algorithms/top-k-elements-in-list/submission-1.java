class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        PriorityQueue<Integer> q =
                         new PriorityQueue<>((a, b) -> map.get(a) - map.get(b));

        for(Integer key : map.keySet()){
            q.offer(key);
            if(q.size() > k) q.poll();
        }

        int idx = 0;
        int[] res = new int [k];

        while(!q.isEmpty()){
            res[idx++] = q.poll();
        }
        return res;
    }
}
