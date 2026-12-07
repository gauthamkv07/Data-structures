class Solution {
    public int minimumBuckets(String sb) {
        int n = sb.length(), res = 0;

        StringBuilder hamsters = new StringBuilder(sb);

        if(n == 1 && hamsters.charAt(0) == 'H') return -1;

        for(int i = 0; i < n; i++) {
            if(hamsters.charAt(i) == '.' || hamsters.charAt(i) == 'B') continue;
            
            if(i == 0 && i + 1 < n && hamsters.charAt(i + 1) == 'H') return -1;
            if(i == n - 1 && i - 1 >= 0 && hamsters.charAt(i - 1) == 'H') return -1;
            if((i - 1 >= 0 && hamsters.charAt(i - 1) == 'H') &&  (i + 1 < n && hamsters.charAt(i + 1) == 'H')) return -1;

            if((i - 1 >= 0 && hamsters.charAt(i - 1) == 'B') ||  (i + 1 < n && hamsters.charAt(i + 1) == 'B')) continue;

            if(i + 1 < n && hamsters.charAt(i + 1) == '.') {
                hamsters.setCharAt(i + 1, 'B');
                res++;
                continue;
            }

            hamsters.setCharAt(i - 1, 'B');
            res++;
        }

        return res;
    }
}