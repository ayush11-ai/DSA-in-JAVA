class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int low = 0;
        int high = k-1;
        int sum = 0;
        double avg = 0;
        int n = nums.length;
        double res = 0;


        for(int i=low ; i<=high ; i++){
            sum = sum+nums[i];
        }

            avg = (double)sum/k;
            res = avg;

        while(high<n){
            low++;
            high++;

            if(high==n){
                break;
            }

            sum=sum+nums[high];

            sum=sum-nums[low-1];

            avg = (double)sum/k;
            res = Math.max(res,avg);
        }

        return res;
    }
}