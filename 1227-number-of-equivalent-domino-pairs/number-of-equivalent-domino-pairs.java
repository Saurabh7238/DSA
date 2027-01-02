import java.util.*;

class Solution {
    public int numEquivDominoPairs(int[][] dominoes) {
        HashMap<String, Integer> map = new HashMap<>();
        int count = 0;

        for (int i = 0; i < dominoes.length; i++) {
            int a = Math.min(dominoes[i][0], dominoes[i][1]);
            int b = Math.max(dominoes[i][0], dominoes[i][1]);

            String key = a + "," + b;

            int freq = map.getOrDefault(key, 0);

            count += freq;

            map.put(key, freq + 1);
        }

        return count;
    }
}