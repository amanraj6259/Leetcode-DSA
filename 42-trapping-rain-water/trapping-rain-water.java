class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int arrLeft[] = new int[n];
        int arrRight[] = new int[n];
        arrLeft[0]=height[0];
        arrRight[n-1]=height[n-1];
        int sum=0;
        for(int i=1;i<n;i++)
        {
            arrLeft[i]= Math.max(arrLeft[i-1],height[i]);
        }
        for(int i=n-2;i>=0;i--)
        {
            arrRight[i]=Math.max(arrRight[i+1],height[i]);
        }
        for(int i=0;i<n;i++)
        {
          sum+=Math.min(arrRight[i],arrLeft[i])-height[i];
        }
        return sum;
        
    }
}