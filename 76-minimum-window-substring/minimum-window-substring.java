class Solution {
    public String minWindow(String s, String t) {
        int i = 0;
        int j = 0;
        int[] freq = new int[128];
        int required = t.length();
        int mini = Integer.MAX_VALUE;
        int start = 0;
        int minLength = 0;
        int n = s.length();
        for (char ch : t.toCharArray()) {
            freq[ch]++;
        }
        while (j < n) {
            if (freq[s.charAt(j)] > 0) {
                required--;
            }
            freq[s.charAt(j)]--;
            while (required == 0) {
                if(j-i+1<mini)
                {
                 minLength = j-i+1;
                 mini=j-i+1;
                 start=i;
                }
                char ch = s.charAt(i);
                freq[ch]++;
                if (freq[s.charAt(i)] > 0) {
                    required++;
                }
                i++;
             
            }
            j++;
        }
        return s.substring(start,start+minLength);
    }
}