import java.util.Arrays;

class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int sumA = 0;
        int sumB = 0;

        for (int i = 0; i < aliceSizes.length; i++) {
            sumA += aliceSizes[i];
        }

        for (int i = 0; i < bobSizes.length; i++) {
            sumB += bobSizes[i];
        }

        Arrays.sort(bobSizes);

        int diff = (sumB - sumA) / 2;

        for (int i = 0; i < aliceSizes.length; i++) {
            int required = aliceSizes[i] + diff;

            int st = 0;
            int end = bobSizes.length - 1;

            while (st <= end) {
                int mid = st + (end - st) / 2;

                if (bobSizes[mid] == required) {
                    int[] ans = new int[2];
                    ans[0] = aliceSizes[i];
                    ans[1] = bobSizes[mid];
                    return ans;
                } 
                else if (bobSizes[mid] < required) {
                    st = mid + 1;
                } 
                else {
                    end = mid - 1;
                }
            }
        }

        return new int[0];
    }
}