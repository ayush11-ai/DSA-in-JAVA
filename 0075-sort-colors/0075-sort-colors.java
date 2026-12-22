class Solution {
    public void sortColors(int[] nums) {
        int i = 0;
        int j = 0;
        int k = nums.length-1;


        for(j=0 ; j<=k ; j++){
            if(nums[j]==0){
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                i++;
            }
            else if(nums[j]==2){
                int temp2 = nums[j];
                nums[j] = nums[k];
                nums[k] = temp2;
                k--;
                j--;
            }
        }

    }
}