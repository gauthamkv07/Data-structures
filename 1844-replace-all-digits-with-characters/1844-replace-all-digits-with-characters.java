class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        char c = s.charAt(0);

        for(int i = 0; i < n; i ++) {
            if(i % 2 == 0) {
                c = s.charAt(i);
                sb.append(c);
                continue;
            }

            c = (char) (c + s.charAt(i) - '0');
            sb.append(c);
        }

        return sb.toString();
    }
}