class Solution {
    public String minWindow(String s, String t) {   
        int m = s.length();
        int n = t.length();
        if(m<n){
            return "";
        }
        
        int[] freq = new int[256];
        for(int i=0 ; i<n ; i++){
            freq[t.charAt(i)]++;
        }

        int low = 0;
        int needed = n;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for(int high=0 ; high<m ; high++){
            char c = s.charAt(high);
            if(freq[c]>0){
                needed--;
            }
            freq[c]--;

            while(needed==0){
                int len = high-low+1; 
                if(len<minLen){
                    minLen=len;
                    start=low;
                }

                char leftChar = s.charAt(low);
                freq[leftChar]++;
                if (freq[leftChar] > 0) {
                    needed++;
                }
                low++;  
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);

    }
}