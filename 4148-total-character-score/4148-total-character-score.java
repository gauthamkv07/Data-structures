class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] cnt = new int[26];
        int res = 0, n = limits.length;

        for(int i = 0; i < n; i++) cnt[chars.charAt(i) - 'a'] = limits[i];

        for(char c: word.toCharArray()) {
            int key = c - 'a';
            if(cnt[key] == 0) continue;
            cnt[key]--;
            res++;
        }

        return res;
    }
}