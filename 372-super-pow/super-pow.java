class Solution {
    public int superPow(int a, int[] b) {

        int ans = 1;

        for (int i = 0; i < b.length; i++) {
            ans = (pow(ans, 10) * pow(a, b[i])) % 1337;
        }

        return ans;
    }

    public int pow(int a, int b) {
        int ans = 1;

        a = a % 1337;

        while (b > 0) {
            if (b % 2 == 1) {
                ans = (ans * a) % 1337;
            }

            a = (a * a) % 1337;
            b = b / 2;
        }

        return ans;
    }
}