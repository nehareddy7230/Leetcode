class Solution 
{
    public int maxDistance(int[][] grid) 
    {
        Queue<int[]> q = new LinkedList<>();
        int m = grid.length;
        int n = grid[0].length;
        int[][] mat = new int[m][n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(grid[i][j]==1)
                {
                    q.offer(new int[]{i,j});
                }
            }
        }
        int[] dx = {-1,0,0,1};
        int dist = -1;
        int[] dy = {0,-1,1,0};
        if(q.isEmpty() || q.size()==m*n) return -1;
        while(!q.isEmpty())
        {
            dist++;
            int size = q.size();
            for(int i=0;i<size;i++)
            {
                int[] arr = q.remove();
                int row = arr[0];
                int col = arr[1];
                for(int j=0;j<4;j++)
                {
                    int r = row + dx[j];
                    int c = col + dy[j];
                    if(r>=0 && c>=0 && r<m && c<n && grid[r][c]==0)
                    {
                        grid[r][c] = 1;
                        q.offer(new int[]{r,c});
                    }
                }

            }
        }
        return dist;
    }
}