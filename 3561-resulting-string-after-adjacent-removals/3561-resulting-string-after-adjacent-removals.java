class Solution {
    public String resultingString(String s) {
        StringBuilder res = new StringBuilder();

        for(char c: s.toCharArray()) {
            if(res.length() > 0) {
                int val = Math.abs(res.charAt(res.length() - 1) - c);
                if(val == 1 || val == 25) {
                    res.deleteCharAt(res.length() - 1);
                    continue;
                }
            }
            res.append(c);
        }

        return res.toString();
    }
}