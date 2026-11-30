import java.util.*;

class Solution {

    Map<String, PriorityQueue<String>> map = new HashMap<>();
    List<String> result = new ArrayList<>();

    public List<String> findItinerary(List<List<String>> tickets) {

        // Build the graph
        for (List<String> ticket : tickets) {
            String from = ticket.get(0);
            String to = ticket.get(1);

            map.putIfAbsent(from, new PriorityQueue<>());
            map.get(from).offer(to);
        }

        // Start from JFK
        dfs("JFK");

        // Reverse the result
        Collections.reverse(result);

        return result;
    }

    private void dfs(String airport) {

        PriorityQueue<String> destinations = map.get(airport);

        while (destinations != null && !destinations.isEmpty()) {

            String next = destinations.poll();

            dfs(next);
        }

        result.add(airport);
    }
}