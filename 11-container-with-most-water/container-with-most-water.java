class Solution {
    public int maxArea(int[] height) {
      int n =  height.length;
      int left=0;
      int right=n-1;
      int maxSum=0;
      while(left<right)
      {
        int h = Math.min(height[left],height[right]);
        int width = right-left;
        int a = h*width;
        if(height[left]<height[right])
        {
            left++;
        }
        else if(height[right]<height[left])
        {
            right--;
        }
        else{
            left++;
        }
        maxSum = Math.max(maxSum,a);
      }
      return maxSum;
    }
}