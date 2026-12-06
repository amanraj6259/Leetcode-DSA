class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer,Integer> mp = new HashMap<>();

        List<Integer> list = new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }
        for(var map: mp.entrySet())
        {
          if(map.getValue()>nums.length/3)
          {
            list.add(map.getKey());
          }
        }
        return list;
        
    }
}