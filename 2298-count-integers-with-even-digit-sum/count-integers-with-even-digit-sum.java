class Solution {
    public int countEven(int n) {

        int count = 0;

        for (int i = 1; i <= n; i++) {

            int ans = 0;
            int num = i;

            while (num > 0) {
                int m = num % 10;
                num = num / 10;
                ans += m;
            }

            if (ans % 2 == 0) {
                count++;
            }
        }

        return count;
    }
}