class Solution {
    public int maxProduct(int[] nums) {
        int n =nums.length;
        int maxProduct = nums[0];
        int minProduct =nums[0];
        int result= nums[0];
        for(int i=1;i<n;i++)
        {
            int curr=nums[i];
            maxProduct= maxProduct*nums[i];
            minProduct=minProduct*nums[i];

            int newMax= Math.max(curr,Math.max(maxProduct,minProduct));
            int newMin = Math.min(curr,Math.min(minProduct,maxProduct));

            maxProduct =newMax;
            minProduct = newMin;

            result =Math.max(result,maxProduct);
        }
        return result;
    }
}