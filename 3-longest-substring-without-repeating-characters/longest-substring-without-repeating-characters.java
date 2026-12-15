class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n= s.length();
        int maxi=0;
        Set<Character> st = new HashSet<Character> ();
        int j=0;
        int i=0;
        while(i<n)
        {
            if(st.contains(s.charAt(i)))
            {
                st.remove(s.charAt(j));
                j++;
            }
            else{
                st.add(s.charAt(i));
                maxi=Math.max(maxi,st.size());
                i++;
            }
        }
        return maxi;
        
    }
}