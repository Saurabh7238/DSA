class Solution {
    public int max(int[] nums) {
        int mx = nums[0];

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > mx) {
                mx = nums[i];
            }
        }
        return mx;
    }

    public int min(int[] nums) {
        int mi = nums[0];

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < mi) {
                mi = nums[i];
            }
        }
        return mi;
    }

    public int smallestRangeII(int[] nums, int k) {
        Arrays.sort(nums);

        int n = nums.length;
        int ans = max(nums) - min(nums);

        for (int i = 0; i < n - 1; i++) {

            int mx = Math.max(nums[n - 1] - k, nums[i] + k);

            int mi = Math.min(nums[0] + k, nums[i + 1] - k);

            int diff = mx - mi;

            if (diff < ans) {
                ans = diff;
            }
        }

        return ans;
    }
}