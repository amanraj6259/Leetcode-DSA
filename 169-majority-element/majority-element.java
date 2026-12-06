class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> mp = new HashMap<>();
        int maxi=0;
        int val=0;
        for(int i=0;i<nums.length;i++)
        {
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        
        }
        for(Map.Entry<Integer,Integer> map: mp.entrySet())
        {
             if(map.getValue()>maxi)
            {
                val=map.getKey();
                maxi=map.getValue();
            }
        }
        // mp.forEach((k,v)->{
        //     if(v>maxi)
        //     {
        //         val=k;
        //         maxi=v;
        //     }
        // });
        return val;


    }
}