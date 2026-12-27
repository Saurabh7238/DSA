import java.util.Arrays;

class Solution {
    public int findGCD(int[] nums) {

        Arrays.sort(nums);

        int ans = 0;
        int n = nums.length;

        for (int i = 1; i <= nums[0]; i++) {

            if (nums[0] % i == 0 && nums[n - 1] % i == 0) {
                ans = i;
            }
        }

        return ans;
    }
}