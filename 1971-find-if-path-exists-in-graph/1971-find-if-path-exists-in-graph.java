import java.util.*;
class Solution {
    static boolean flag;
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> adj = new ArrayList<>();
        flag = false;
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++)
        {
            for(int j=0;j<edges[0].length;j++)
            {
                int val1 = edges[i][0];
                int val2 = edges[i][1];
                adj.get(val1).add(val2);
                adj.get(val2).add(val1);
            }
        }
        boolean[] visited = new boolean[n];
        return dfs(adj,source,destination,visited,n,source);
    }
    public boolean dfs(List<List<Integer>> adj,int src,int dst,boolean[] visited,int n,int cur)
    {
        if(cur==dst) 
        {
           return true;
        }
        visited[cur] = true;
        for(int i : adj.get(cur))
        {
            if(!visited[i])
            {
            if(dfs(adj,src,dst,visited,n,i))
            return true;
            }
        }
        return false;
    }
}