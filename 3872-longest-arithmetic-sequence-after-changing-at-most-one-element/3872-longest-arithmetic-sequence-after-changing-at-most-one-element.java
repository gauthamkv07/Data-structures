class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        if(n <= 3) return n; 

        int[][] pre = new int[n][2], suff = new int[n][2];

        int ans = 0;

        pre[0][0] = 1;
        suff[n-1][0] = 1;

        for(int i = 1; i < n; i++) {
            int diff = nums[i] - nums[i-1];

            if(i > 1 && diff == pre[i-1][1]) pre[i][0] = pre[i-1][0] + 1; 
            else pre[i][0] = 2;

            pre[i][1] = diff;
            
            ans = Math.max(pre[i][0], ans);
        }

        if(ans == n || ans + 1 == n) return n;

        ans++;

        for(int i = n - 2; i >= 0; i--) {
            int diff = nums[i+1] - nums[i];

            if(i < n-2 && diff == suff[i+1][1]) suff[i][0] = suff[i+1][0] + 1;
            else suff[i][0] = 2;

            suff[i][1] = diff;

            ans = Math.max(suff[i][0], ans); 
        }

        for(int i = 1; i < n-1; i++) {
            int diff = nums[i+1] - nums[i-1];

            if(diff % 2 != 0) continue;

            diff /= 2;

            if(diff == pre[i-1][1]) ans = Math.max(pre[i-1][0] + 2, ans);
            if(diff == suff[i+1][1]) ans = Math.max(suff[i+1][0] + 2, ans);

            if(pre[i-1][1] == suff[i+1][1] && pre[i-1][1] == diff) ans = Math.max(pre[i-1][0] + suff[i+1][0] + 1, ans);
        }

        return ans;
    }
}