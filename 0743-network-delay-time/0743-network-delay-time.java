class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0;i<=n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<times.length;i++)
        {
            int u = times[i][0];
            int v = times[i][1];
            int w = times[i][2];
            adj.get(u).add(new int[] {v,w});
        }
        int[] dist = new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        pq.offer(new int[]{k,0});
        dist[k-1] = 0;
        while(!pq.isEmpty())
        {
            int[] arr = pq.poll();
            int u = arr[0];
            int d = arr[1];
            //if(d > dist[u-1]) continue;
            for(int[] neighbor:adj.get(u))
            {
                int v = neighbor[0];
                int w = neighbor[1];
                int newd = d + w;
                if(newd<dist[v-1])
                {
                    dist[v-1] = newd;
                    pq.offer(new int[]{v,newd});
                }
            }
        }
        int max = Integer.MIN_VALUE;
        for(int i=0;i<n;i++)
        {
            max = Math.max(max,dist[i]);
        }
        if(max==Integer.MAX_VALUE) return -1;
        return max;
    }
}