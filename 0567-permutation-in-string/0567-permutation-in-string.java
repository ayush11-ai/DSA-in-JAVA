import java.util.*;
class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character,Integer> f = new HashMap<>();
        HashMap<Character,Integer> wf = new HashMap<>();

        for(int i=0 ; i<s1.length() ; i++){
            f.put(s1.charAt(i),f.getOrDefault(s1.charAt(i),0)+1);
        }

        int low = 0;
        
        for(int high=0 ; high<s2.length() ; high++){
            wf.put(s2.charAt(high),wf.getOrDefault(s2.charAt(high),0)+1);

            if(high-low+1 > s1.length()){
                wf.put(s2.charAt(low),wf.getOrDefault(s2.charAt(low),0)-1);
                if(wf.get(s2.charAt(low)) == 0){
                    wf.remove(s2.charAt(low));
                }
                low++;
            }

            if(f.equals(wf)){
                return true;
            }
        }
        return false;
    }
}