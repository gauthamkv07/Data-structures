class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length, m = operations.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = m - 1; i >= 0; i--) {
            int x = operations[i][0];
            int y = operations[i][1];
            map.put(x, map.containsKey(y)? map.get(y): y);
        }

        for(int i = 0; i < n; i++) if(map.containsKey(nums[i])) nums[i] = map.get(nums[i]);

        return nums;
    }
}