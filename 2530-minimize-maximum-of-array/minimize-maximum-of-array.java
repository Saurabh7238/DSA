class Solution {
    public int minimizeArrayValue(int[] nums) {
        int st = 0;
        int end = 0;

        for (int i = 0; i < nums.length; i++) {
            end = Math.max(end, nums[i]);
        }

        int ans = end;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            long sum = 0;
            boolean possible = true;

            for (int i = 0; i < nums.length; i++) {
                sum += nums[i];

                if (sum > (long) mid * (i + 1)) {
                    possible = false;
                    break;
                }
            }

            if (possible) {
                ans = mid;
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }

        return ans;
    }
}