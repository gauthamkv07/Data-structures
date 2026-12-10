class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++) map.put(nums[i], i);

        for(int[] operation: operations) {
            int x = operation[0], y = operation[1];

            int i = map.get(x);

            map.remove(x);
            map.put(y, i);

            nums[i] = y;
        }

        return nums;
    }
}