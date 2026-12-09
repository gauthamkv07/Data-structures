class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length(), n = sub.length();

        Map<Character, Set<Character>> map = new HashMap<>();

        for(char[] mapping: mappings) map.computeIfAbsent(mapping[0], k-> new HashSet<>()).add(mapping[1]);

        for(int i = 0; i < m - n + 1; i++) {
            for(int j = 0; j < n; j++) {
                char char1 = s.charAt(i + j), char2 = sub.charAt(j);
                if(char1 != char2 && (!map.containsKey(char2) || !map.get(char2).contains(char1))) break;
                if(j == n-1) return true;
            }
        }

        return false;
    }
}