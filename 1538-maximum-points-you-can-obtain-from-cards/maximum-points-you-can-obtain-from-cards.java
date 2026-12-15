class Solution {
    public int maxScore(int[] cardPoints, int k) {
        // here we have max possibilities all left and all right 
        int sum =0;
        int maxi=0;
        int n=cardPoints.length;
        for(int i=0;i<k;i++)
        {
            sum+=cardPoints[i];
        }
        maxi=Math.max(maxi,sum);
        int j=n-1;
        for(int i=k-1;i>=0;i--)
        {
            sum-=cardPoints[i];
            sum+=cardPoints[j];
            j--;
            maxi=Math.max(maxi,sum);
        
        }
        return maxi;
        
    }
}