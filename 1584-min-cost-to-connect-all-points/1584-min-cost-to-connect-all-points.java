class Solution {
    int[] parent;
    public int minCostConnectPoints(int[][] points) {
        /* prims
        int ans=0;
        int[] mindist = new int[points.length];
        boolean[] visited = new boolean[points.length];
        Arrays.fill(mindist,Integer.MAX_VALUE);
        mindist[0] = 0;
        for(int i=0;i<points.length;i++)
        {
            int u =-1;
            for(int j=0;j<points.length;j++)
            {
                if(!visited[j] && (u==-1 || mindist[j]<mindist[u]))
                {
                    u = j;
                }
            }
            visited[u] = true;
            ans = ans + mindist[u];
            for(int v=0;v<points.length;v++)
            {
                if(!visited[v])
                {
                    int dist = Math.abs(points[u][0] - points[v][0])+Math.abs(points[u][1]-points[v][1]);
                    mindist[v] = Math.min(mindist[v],dist);
                }
            }
        }
        return ans;
        */
        // kruskals
        List<int[]> edges = new ArrayList<>();
        for(int i=0;i<points.length;i++)
        {
            for(int j=i+1;j<points.length;j++)
            {
                int cost = Math.abs(points[i][0] - points[j][0])+Math.abs(points[i][1] - points[j][1]);
                edges.add(new int[]{cost,i,j});
            }
        }
        Collections.sort(edges,(a,b)->Integer.compare(a[0],b[0]));
        parent = new int[points.length];
        for(int i=0;i<points.length;i++)
        {
            parent[i] = i;
        }
        int cost = 0;
        int count = 0;
        for(int[] val:edges)
        {
            int c = val[0];
            int u = val[1];
            int v = val[2];
            int p1 = find(u);
            int p2 = find(v);
            if(p1!=p2)
            {
                parent[p1] = p2;
                cost = cost + c;
                count++;
                if(count==points.length-1)
                {
                    return cost;
                }
            }
        }
        return cost;
    }
    public int find(int x)
    {
        if(parent[x] ==x)
        {
            return x;
        }
        return parent[x] = find(parent[x]);
    }
}