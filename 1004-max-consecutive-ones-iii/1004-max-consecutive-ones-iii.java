class Solution {
    public int longestOnes(int[] nums, int k) {
        int low = 0;
        int high = 0;
        int n = nums.length;
        HashMap<Integer,Integer> f = new HashMap<>();
        int len = high - low + 1;
        int maxFreq = 0;
        int res = 0;


        for(high=0 ; high<n ; high++){
            f.put(nums[high] , f.getOrDefault(nums[high],0)+1);
          //  maxFreq = Math.max(maxFreq , f.get(nums[high]));
            maxFreq = f.getOrDefault(1, 0);

            while((high-low+1) - maxFreq > k){
                f.put(nums[low] , f.get(nums[low])-1);

                if(f.get(nums[low])==0){
                    f.remove(nums[low]);
                }

                low++;
            }

            len = high - low + 1;
            res = Math.max(res,len); 

        }
        return res;
    }
}