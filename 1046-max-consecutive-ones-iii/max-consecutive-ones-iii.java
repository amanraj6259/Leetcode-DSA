class Solution {
    public int longestOnes(int[] nums, int k) {
         int l=0;
         int maxi=0;
         int sum =0;
         int n=nums.length;
         int count=0;
         for(int r=0;r<n;r++)
         {
            if(nums[r]==0)
            {
                count++;
                sum++;
            }
            sum+=nums[r];
            while(count>k)
            {
                if(nums[l]==0)
                {
                    count--;
                    sum--;
                }
                sum-=nums[l];
                l++;
            }
           // maxi=Math.max(maxi,r-l+1);
            maxi=Math.max(maxi,sum);
         }
         return maxi;
        
    }
}