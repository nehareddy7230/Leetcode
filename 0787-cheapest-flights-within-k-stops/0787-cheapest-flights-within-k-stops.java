
import java.util.*;

class Solution {
    public int findCheapestPrice(int n, int[][] flights,
                                 int src, int dst, int k) {

        List<List<int[]>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] flight : flights) {
            adj.get(flight[0]).add(
                new int[]{flight[1], flight[2]});
        }

        int[][] dist = new int[n][k + 2];

        for(int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a,b) -> Integer.compare(a[1], b[1]));

        pq.offer(new int[]{src, 0, 0});
        dist[src][0] = 0;

        while(!pq.isEmpty()) {

            int[] arr = pq.poll();

            int u = arr[0];
            int cost = arr[1];
            int flightsTaken = arr[2];

            if(cost > dist[u][flightsTaken]) continue;

            if(u == dst) return cost;

            if(flightsTaken == k + 1) continue;

            for(int[] neighbor : adj.get(u)) {

                int v = neighbor[0];
                int w = neighbor[1];

                int newCost = cost + w;
                int newFlights = flightsTaken + 1;

                if(newCost < dist[v][newFlights]) {
                    dist[v][newFlights] = newCost;

                    pq.offer(new int[]{
                        v, newCost, newFlights
                    });
                }
            }
        }

        return -1;
    }
}
