class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupId = m;
        for(int i = 0; i < n; i++) if(group[i] == -1) group[i] = groupId++;

        Map<Integer, List<Integer>> itemGraph = new HashMap<>();
        int[] indegree = new int[n];
        for(int i = 0; i < n; i++) itemGraph.put(i, new ArrayList<>());

        Map<Integer, List<Integer>> groupGraph = new HashMap<>();
        int[] graphIndegree = new int[groupId];
        for(int i = 0; i < groupId; i++) groupGraph.put(i, new ArrayList<>());

        for(int i = 0; i < n; i++) {
            for(int j: beforeItems.get(i)) {
                itemGraph.get(j).add(i);
                indegree[i]++;

                if(group[i] != group[j]) {
                    groupGraph.get(group[j]).add(group[i]);
                    graphIndegree[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topSort(itemGraph, indegree, n);
        List<Integer> groupOrder = topSort(groupGraph, graphIndegree, groupId);

        if(itemOrder.isEmpty() || groupOrder.isEmpty()) return new int[0];

        Map<Integer, List<Integer>> orderGroups = new HashMap<>();
        List<Integer> res = new ArrayList<>();

        for(int i: itemOrder) orderGroups.computeIfAbsent(group[i], k -> new ArrayList<>()).add(i);

        for(int index: groupOrder) res.addAll(orderGroups.getOrDefault(index, new ArrayList<>()));

        return res.stream().mapToInt(Integer::intValue).toArray();
    }

    public List<Integer> topSort(Map<Integer, List<Integer>> graph, int[] indegree, int n) {
        List<Integer> bfs = new ArrayList<>();

        for(int i = 0; i < n; i++) if(indegree[i] == 0) bfs.add(i);

        for(int i = 0; i < bfs.size(); i++) for(int j: graph.get(bfs.get(i))) if(--indegree[j] == 0) bfs.add(j);

        return bfs.size() == n? bfs : new ArrayList<>();
    }
}