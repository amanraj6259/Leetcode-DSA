class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int mini =nums[0];
        int maxi=nums[0];
     
        int miniSum=nums[0];
        int totalSum =nums[0];
        int currentSum =nums[0];
        for(int i=1;i<nums.length;i++)
        {
            currentSum =Math.max(nums[i],nums[i]+currentSum);
            maxi=Math.max(maxi,currentSum);

            miniSum =Math.min(nums[i],miniSum+nums[i]);
            mini=Math.min(miniSum,mini);
            totalSum+=nums[i];
          
         
        }
        if(maxi<0)
        {
            return maxi;
        }
        return Math.max(maxi,totalSum-mini);
        
    
        
    }
}