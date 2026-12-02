class Solution {
    class DSU {
        int n;
        int[] parent;

        public DSU(int n) {
            this.n = n;
            parent = new int[n];

            for(int i = 0; i < n; i++) parent[i] = i;
        }

        public int find(int x) {
            while(x != parent[x]) x = parent[x] = parent[parent[x]];
            return x;
        }

        public void union(int x, int y) {
            x = find(x);
            y = find(y);

            if(x < y) parent[y] = x;
            else parent[x] = y;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        DSU dsu = new DSU(n);

        for(List<Integer> pair: pairs) {
            int x = pair.get(0);
            int y = pair.get(1);

            dsu.union(x,y);
        }

        int[] root = new int[n];

        for(int i = 0; i < n; i++) root[i] = dsu.find(i);

        StringBuilder[] letters = new StringBuilder[n];

        for(int i = 0; i < n; i++) {
            if(letters[root[i]] == null) letters[root[i]] = new StringBuilder();
            letters[root[i]].append(s.charAt(i));
        }

        for(StringBuilder chars: letters) {
            if(chars == null) continue;
            char[] sorted = chars.toString().toCharArray();
            Arrays.sort(sorted);
            chars.setLength(0);
            chars.append(sorted).reverse();
        }

        StringBuilder result = new StringBuilder();

        for(int i = 0; i < n; i++) {
            StringBuilder chars = letters[root[i]];
            result.append(chars.charAt(chars.length() - 1));
            chars.setLength(chars.length() - 1);
        }

        return result.toString();
    }
}