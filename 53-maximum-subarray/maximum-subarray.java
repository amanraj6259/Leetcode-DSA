class Solution {
    public int maxSubArray(int[] nums) {
        int currentSum =nums[0];
        int maxi=nums[0];
        for(int i=1;i<nums.length;i++)
        {
        
            currentSum =Math.max(nums[i], currentSum+nums[i]);
            maxi=Math.max(maxi,currentSum);

        }
        return maxi;
        
    }
}