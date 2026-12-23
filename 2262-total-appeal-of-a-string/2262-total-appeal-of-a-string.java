class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long res = 0;
        int[] prevPosition = new int[26];
        Arrays.fill(prevPosition, -1);

        for(int i = 0; i < n; i++) {
            int key = s.charAt(i) - 'a';
            int left = prevPosition[key];

            res += (long) (n - i) * (i - left);

            prevPosition[key] = i;
        }

        return res;       
    }
}