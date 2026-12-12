class Solution {
    public long maxProduct(int[] nums) {
        long res = 100000;

        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE;

        for(int num: nums) {
            long val = (long) Math.abs(num);

            if(val > max1) {
                max2 = max1;
                max1 = val;
                continue;
            }

            if(val > max2) max2 = val;
        }

        return res * max1 * max2;
    }
}