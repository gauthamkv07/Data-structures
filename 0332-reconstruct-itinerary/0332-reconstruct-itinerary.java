class Solution {
    Map<String, PriorityQueue<String>> map;
    List<String> route;

    public List<String> findItinerary(List<List<String>> tickets) {
        map = new HashMap<>();
        route = new ArrayList<>();

        for(List<String> ticket: tickets) map.computeIfAbsent(ticket.get(0), k -> new PriorityQueue<>()).add(ticket.get(1));
        
        Stack<String> stack = new Stack<>();
        stack.push("JFK");

        while(!stack.isEmpty()) {
            String airport = stack.peek();
            PriorityQueue<String> queue = map.get(airport);

            if(queue == null || queue.isEmpty()) {
                route.add(stack.pop());
                continue;
            }

            airport = queue.poll();
            stack.push(airport);
        }

        Collections.reverse(route);
        return route;
    }
}