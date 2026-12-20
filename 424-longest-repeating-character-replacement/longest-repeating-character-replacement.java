class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq =  new int[28];
        int maxFreq = 0;
        int maxi=0;
        int i=0;
        int j=0;
        while(j<s.length())
        {
            char ch = s.charAt(j);
            freq[ch-'A']++;
            maxFreq= Math.max(maxFreq,freq[ch-'A']);
            while((j-i+1)-maxFreq>k)
            {
               freq[s.charAt(i)-'A']--;
               i++;
            }
            maxi=Math.max(maxi,j-i+1);
            j++;
        }
        return maxi;
}
}