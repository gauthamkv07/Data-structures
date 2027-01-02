class Solution {
    public int secondHighest(String s) {
       int first = -1, sec = -1;

        for(char c: s.toCharArray()) {
            if(!Character.isDigit(c)) continue;

            int num = c - '0';

            if(num > first) {
                sec = first;
                first = num;
                continue;
            }

            if(num < first && num > sec) sec = num;
        }

        return sec;
    }
}