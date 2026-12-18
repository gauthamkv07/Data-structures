class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] pre = new long[n+1];
        long[] cs = new long[n+1];

        long[] dp = new long[n+1];
        Arrays.fill(dp, Long.MAX_VALUE);
        
        for(int i = 1; i <= n; i++) {
            pre[i] = pre[i-1] + nums[i-1];
            cs[i] = cs[i-1] + cost[i-1];
        }
        dp[0] = 0;
        for(int i = 1; i <= n;i++) {
            for(int j = 0; j < i; j++) {
                long val = dp[j] + (pre[i] * (cs[i] - cs[j])) + (long) k * (cs[n] - cs[j]);
                dp[i] = Math.min(dp[i], val);
            }
        }

        return dp[n];
    }
}