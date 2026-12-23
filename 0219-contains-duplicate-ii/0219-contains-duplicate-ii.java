class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int low = 0;
        HashMap<Integer, Integer> f = new HashMap<>();

        for (int high = 0; high < nums.length; high++) {
            int val = nums[high];
            f.put(val, f.getOrDefault(val, 0) + 1);

            while (high - low > k) {
                int old = nums[low];
                f.put(old, f.get(old) - 1);
                low++;
            }

            if (f.get(val) >= 2) {
                return true;
            }
        }

        return false;
    }
}