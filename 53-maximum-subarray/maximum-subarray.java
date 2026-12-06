class Solution {
    public int maxSubArray(int[] nums) {
        int currentSum =0;
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++)
        {
        
            currentSum +=nums[i];
            maxi=Math.max(maxi,currentSum);
            if(currentSum<=-1)
            {
                currentSum=0;
            }
            

        }
        return maxi;
        
    }
}