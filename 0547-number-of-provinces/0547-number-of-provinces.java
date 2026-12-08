class Solution {
    public int findCircleNum(int[][] isConnected) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<isConnected.length;i++)
        {
            adj.add(new ArrayList<>());
        }
        int c=0;
        for(int i=0;i<isConnected.length;i++)
        {
            for(int j=0;j<isConnected[0].length;j++)
            {
                if(i!=j)
                {
                    if(isConnected[i][j]==1)
                    {
                    int u = i;
                    int v = j;
                    adj.get(u).add(v);
                    }
                }
            }
        }
        boolean[] visited = new boolean[isConnected.length];
        for(int i=0;i<isConnected.length;i++)
        {
            if(!visited[i])
            {
                dfs(adj,visited,i);
                c++;
            }
        }
        return c;
    }
    public void dfs(List<List<Integer>> adj,boolean[] visited,int i)
    {
        visited[i] = true;
        for(int j : adj.get(i))
        {
            if(!visited[j])
            {
                dfs(adj,visited,j);
            }
        }
    }
}