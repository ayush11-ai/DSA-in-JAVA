class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int low = 0;
        int high = 0;
        int n = nums.length;
        int res = Integer.MAX_VALUE;
        int sum = 0;
        

        while(high<n){
            sum = sum + nums[high];

            while(sum>=target){
                int len = high-low+1;
                res = Math.min(res,len);
                low++;
                
                if(low==n){
                    break;
                }

                sum = sum - nums[low-1];
            }

            high++;
        }
        
        if (res == Integer.MAX_VALUE) {
            return 0;
        }

        return res;
    }
    
}