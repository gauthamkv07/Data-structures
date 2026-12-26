class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();
        int[] cnt = new int[101];

        for(int bulb: bulbs) cnt[bulb] = cnt[bulb] == 0? 1: 0;

        for(int i = 1; i < 101; i++) if(cnt[i] == 1) res.add(i);

        return res;
    }
}