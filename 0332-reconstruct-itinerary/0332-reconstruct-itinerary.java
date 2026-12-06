class Solution {
    Map<String, PriorityQueue<String>> map;
    List<String> route;

    public List<String> findItinerary(List<List<String>> tickets) {
        map = new HashMap<>();
        route = new ArrayList<>();

        for(List<String> ticket: tickets) map.computeIfAbsent(ticket.get(0), k -> new PriorityQueue<>()).add(ticket.get(1));
        visit("JFK");
        Collections.reverse(route);
        return route;
    }

    private void visit(String airport) {
        PriorityQueue<String> queue = map.get(airport);

        while(queue != null && !queue.isEmpty()) visit(queue.poll());

        route.add(airport);
    }
}