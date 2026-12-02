class Solution 
{
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        List<List<int[]>> adj = new ArrayList<>();
        HashMap<Integer,Integer> hm = new HashMap<>();
        
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++)
        {
            adj.get(edges[i][0]).add(new int[]{edges[i][1],edges[i][2]});
            adj.get(edges[i][1]).add(new int[]{edges[i][0],edges[i][2]});
        }
        int mincount = Integer.MAX_VALUE;
        int key = 0;
        for(int src=0;src<n;src++)
        {
            PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        pq.offer(new int[]{src,0});
        int[] dist = new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[src] = 0;
        while(!pq.isEmpty())
        {
            int[] arr = pq.poll();
            int u = arr[0];
            int d = arr[1];
            for(int[] neighbor:adj.get(u))
            {
                int v = neighbor[0];
                int w = neighbor[1];
                int nwd = w+d;
                if(nwd<dist[v])
                {
                    dist[v] = nwd;
                    pq.offer(new int[]{v,nwd});
                }
            }
        }
        int count = 0;
        for(int i=0;i<n;i++)
        {
            if(dist[i]<=distanceThreshold)
            {
                count++;
            }
        }
        if(count<=mincount)
        {
            mincount = count;
            key = src;
        }
        }
        return key;
    }
}