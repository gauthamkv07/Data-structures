class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int res = 0;

        for(int i = 0; i < n; i++) {
            if(hamsters.charAt(i) == '.') continue;

            if(i + 1 < n && hamsters.charAt(i + 1) == '.') {
                res++;
                i += 2;
                continue;
            }

            if(i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                res++;
                continue;
            }

            return -1;
        }

        return res;
    }
}