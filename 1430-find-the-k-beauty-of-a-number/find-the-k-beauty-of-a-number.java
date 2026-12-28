class Solution {
    public int divisorSubstrings(int num, int k) {
        int count = 0;
        String s = String.valueOf(num);

        for (int i = 0; i <= s.length() - k; i++) {
            int n = Integer.parseInt(s.substring(i, i + k));

            if (n != 0 && num % n == 0) {
                count++;
            }
        }

        return count;
    }
}