class Solution 
{
    public boolean isBipartite(int[][] graph) 
    {
        int n = graph.length;
        Queue<Integer> q = new LinkedList<>();
        q.offer(0);
        int[] color = new int[n];
        Arrays.fill(color,-1);
        boolean flag = true;
        for(int start = 0;start<n;start++)
        {
            if(color[start]!=-1) continue;
            color[start] = 0;
            q.offer(start);
        while(!q.isEmpty())
        {
            int size = q.size();
            for(int i=0;i<size;i++)
            {
                int cur = q.remove();
               int[] arr = graph[cur];
               for(int j=0;j<arr.length;j++)
               {
                 if(color[arr[j]]==-1)
                 {
                    color[arr[j]] = 1 - color[cur];
                    q.offer(arr[j]);
                 }
                 else
                 {
                    if(color[arr[j]] == color[cur])
                    {
                        return false;
                    }
                 }
               }
            }
        }
        }
        return true;
    }
}