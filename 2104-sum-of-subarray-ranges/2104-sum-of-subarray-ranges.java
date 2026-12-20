class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0, n = nums.length;
        Stack<Integer> stack = new Stack<>();

        for(int right = 0; right <= n; right++) {
            while(!stack.isEmpty() && (right == n || nums[stack.peek()] >= nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                ans -= (long) nums[mid] * (right - mid) * (mid - left);
            }
            stack.push(right);
        }

        stack = new Stack<>();

        for(int right = 0; right <= n; right++) {
            while(!stack.isEmpty() && (right == n || nums[stack.peek()] <= nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                ans += (long) nums[mid] * (right - mid) * (mid - left);
            }
            stack.push(right);
        }

        return ans;
    }
}