class Solution {
    public int characterReplacement(String s, int k) {
        int low = 0;
        int high = 0;
        int n = s.length();
        HashMap<Character,Integer> f = new HashMap<>();
        int len = high - low + 1;
        int maxFreq = 0;
        int res = 0;


        for(high=0 ; high<n ; high++){
            f.put(s.charAt(high) , f.getOrDefault(s.charAt(high),0)+1);
            maxFreq = Math.max(maxFreq , f.get(s.charAt(high)));

            while((high-low+1) - maxFreq > k){
                f.put(s.charAt(low) , f.get(s.charAt(low))-1);

                if(f.get(s.charAt(low))==0){
                    f.remove(s.charAt(low));
                }

                low++;
            }

            len = high - low + 1;
            res = Math.max(res,len); 

        }
        return res;
    }
}