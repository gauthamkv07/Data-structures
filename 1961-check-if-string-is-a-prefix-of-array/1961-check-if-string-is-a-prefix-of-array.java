class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int j = 0;

        for(String word: words) {
            if(word.length() > n - j) return false;
            for(char c: word.toCharArray()) {
                if(s.charAt(j) == c) {
                    j++;
                    if(j == n) return true;
                } else {
                    return false;
                }
            }
        }

        return false;
    }
}