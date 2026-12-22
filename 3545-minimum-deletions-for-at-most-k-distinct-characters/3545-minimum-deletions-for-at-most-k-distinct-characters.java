class Solution {
    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        int res = 0, diff = 0;

        int[] bracket = new int[17];

        for(char c: s.toCharArray()) cnt[c-'a']++;

        for(int i = 0; i < 26; i++) {
            if(cnt[i] == 0) continue;
            bracket[cnt[i]]++;
            diff++;
        }

        for(int i = 1; i <= 16; i++) {
            while(bracket[i]-- > 0 && diff > k) {
                res += i;
                diff--;
            }
            if(diff == k) break;  
        }

        return res;
    }
}