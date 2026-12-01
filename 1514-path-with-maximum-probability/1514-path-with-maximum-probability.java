class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) 
    {
        double[] dist = new double[n];
        Arrays.fill(dist,0.0);
        PriorityQueue<double[]> pq = new PriorityQueue<>((a,b)->Double.compare(b[1],a[1]));
        List<List<double[]>> adj = new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++)
        {
            int u = edges[i][0];
            int v = edges[i][1];
            double w = succProb[i];
            adj.get(u).add(new double[]{v,w});
            adj.get(v).add(new double[]{u,w});
        }
        dist[start_node] =1.0;
        pq.add(new double[]{start_node,1.00});
        while(!pq.isEmpty())
        {
            double[] arr = pq.poll();
            int u = (int)arr[0];
            double d = arr[1];
            for(double[] val:adj.get(u))
            {
                int v = (int)val[0];
                double w = val[1];
                double newd = d*w;
                if(newd>dist[v])
                {
                    dist[v] = newd;
                    pq.add(new double[]{v,newd});
                }
            }
        }
        return dist[end_node];
    }
}