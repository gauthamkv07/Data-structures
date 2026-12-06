class Solution {
    
    

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> map = new HashMap<>();
        List<Integer> path = new ArrayList<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        int n = pairs.length;

        for(int[] pair: pairs) {
            int x1 = pair[0], x2 = pair[1];
            map.putIfAbsent(x1, new ArrayDeque<>());
            map.get(x1).add(x2);
            inDegree.put(x2, inDegree.getOrDefault(x2,0) + 1);
            outDegree.put(x1, outDegree.getOrDefault(x1,0) + 1);
        }

        int startNode = -1;

        for(Map.Entry<Integer, Integer> entry: outDegree.entrySet()) {
            int key = entry.getKey(), value = entry.getValue();
            int inValue = inDegree.getOrDefault(key, 0), outValue = value;

            if(outValue > inValue) {
                startNode = key;
                break;
            }
        }

        if(startNode == -1) startNode = pairs[0][0];
        
        Stack<Integer> stack = new Stack<>();
        stack.push(startNode);

        while(!stack.isEmpty()) {
            int node = stack.peek();
            Deque<Integer> queue = map.get(node);

            if(queue == null || queue.isEmpty()) {
                path.add(stack.pop());
                continue;
            }

            int nextNode = queue.poll();
            stack.push(nextNode);
        }

        Collections.reverse(path);

        int[][] res = new int[n][2];

        for(int i = 1; i < path.size(); i++) 
            res[i-1] = new int[]{path.get(i-1), path.get(i)};

        return res;
    }
}