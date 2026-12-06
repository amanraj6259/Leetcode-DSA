class Solution {
    public int maxProduct(int[] nums) {
        
        int maxLeft =Integer.MIN_VALUE;
        int maxRight =Integer.MIN_VALUE;
        int maxLeftProduct =1;
        int maxRightProduct=1;
        
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            maxLeftProduct=maxLeftProduct*nums[i];
            maxLeft = Math.max(maxLeft,maxLeftProduct);
            if(nums[i]==0)
            {
                maxLeftProduct=1;
            }
        }
        for(int i=n-1;i>=0;i--)
        {
            maxRightProduct = maxRightProduct*nums[i];
            maxRight=Math.max(maxRight,maxRightProduct);
            if(nums[i]==0)
            {
                maxRightProduct=1;
            }
        }
        return Math.max(maxLeft,maxRight);
    }
}