class Solution {
    public int minCost(int[] nums, int k) {
        int n = nums.length;

        int[][] dp = new int[n][n];

        for(int i = 0; i < n; i++) {
            int[] freq = new int[n];
            int curr = 0;
            for(int j = i; j < n; j++) {
                int num = nums[j];
                freq[num]++;
                if(freq[num] == 2) curr += 2;
                else if(freq[num] > 2) curr++;
                dp[i][j] = curr;
            }
        }

        int[] f = new int[n+1];
        Arrays.fill(f, Integer.MAX_VALUE);
        f[0] = 0;

        for(int i = 1; i <= n; i++) {
            for(int j = 0; j < i; j++) {
                int val = f[j] + k + dp[j][i-1];
                f[i] = Math.min(val, f[i]);
            }
        }

        return f[n];
    }
}