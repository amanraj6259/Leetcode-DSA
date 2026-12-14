class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> mp = new HashMap<Integer,Integer>();
        int count =0;
        mp.put(0,1);
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
            int remove = sum-k;
            if(mp.containsKey(remove))
            {
                count+=mp.get(remove);
            }
           
                mp.put(sum,mp.getOrDefault(sum,0)+1);
            
        }
        return count;
        
    }
}