class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];

        for(int i = 0; i < n; i++) {
            if(lights[i] == 0) continue;
            int v = lights[i];
            diff[Math.max(0, i - v)] += 1;
            diff[Math.min(n, i + v + 1)] -= 1;
        }
        diff[n] += 1;

        int isLit = 0, len = 0, res = 0;

        for(int i = 0; i <= n; i++) {
            isLit += diff[i];

            if(isLit > 0) {
                res += (len + 2)/3;
                len = 0;
                continue;
            }

            len++;
        }

        return res;
    }
}