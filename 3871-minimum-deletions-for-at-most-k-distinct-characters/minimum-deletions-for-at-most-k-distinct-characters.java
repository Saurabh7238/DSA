import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int count = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                count++;
            }
        }

        if (count <= k) {
            return 0;
        }

        int[] arr = new int[count];
        int index = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                arr[index] = freq[i];
                index++;
            }
        }

        Arrays.sort(arr);

        int delete = 0;
        int extra = count - k;

        for (int i = 0; i < extra; i++) {
            delete += arr[i];
        }

        return delete;
    }
}