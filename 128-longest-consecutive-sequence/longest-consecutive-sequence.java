class Solution {
    public int longestConsecutive(int[] nums) {
     int n=nums.length;
     HashSet<Integer> st = new HashSet<Integer>();
     int maxi=0;
     for(int i=0;i<n;i++)
     {
        st.add(nums[i]);
     }
     for(int it: st){
        if(!st.contains(it-1))
        {
            int count =1;
            while(st.contains(it+1))
            {
                count++;
                it++;
            }
            maxi = Math.max(maxi,count);
        }
     }
     return maxi;
    }
}

