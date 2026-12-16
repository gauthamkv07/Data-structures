class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length, l = 0, res = 0, pre = 0;

        while(l < n) {
            int r = l;
            while(r + 1 < n && nums[r+1] >= nums[r]) r++;

            int length = r - l + 1;
            res = Math.max(res, Math.min(length + 1, n));

            if(l > 0 && pre != 1 && length != 1 && (nums[l-2] <= nums[l] || nums[l-1] <= nums[l+1])) res = Math.max(res, pre + length);
            pre = length;
            l = r + 1;
        }

        return res;
    }
} 