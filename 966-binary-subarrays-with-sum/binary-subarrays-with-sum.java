class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int prefixSum = 0;
        int cnt = 0;
        int j=0;
        Map<Integer, Integer> mp = new HashMap<>();
          mp.put(0,1);
        while (j < nums.length) {
            prefixSum+=nums[j];
            if (mp.containsKey(prefixSum - goal)) {
                cnt += mp.get(prefixSum - goal);

            }
            mp.put(prefixSum, mp.getOrDefault(prefixSum, 0) + 1);
            
            j++;
        }
        return cnt;

    }

}