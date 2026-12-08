class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        if(n == 1) return 0;

        long[] prefix = new long[n + 1];
        long res = Long.MAX_VALUE;
        int index = 0;

        for(int i = 1; i <= n; i++) prefix[i] = nums[i-1] + prefix[i-1];

        for(int i = 1; i <= n; i++) {
            int div1 = i, div2 = n - i == 0? 1 : (n-i);
            long val1 = prefix[i], val2 = prefix[n] - prefix[i];

            long curr = Math.abs((val1/div1) - (val2/div2));
            if(curr < res) {
                index = i-1;
                res = curr;
            }
        }

        return index;
    }
}