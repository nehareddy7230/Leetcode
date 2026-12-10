class Solution 
{
    public int orangesRotting(int[][] grid)
    {
        int fresh = 0;
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j]==2)
                {
                    q.add(new int[]{i,j});
                }
                else if(grid[i][j] == 1)
                {
                    fresh++;
                }
            }
        }
        int[] dr = {-1,0,0,1};
        int[] dc = {0,-1,1,0};
        int min = 0;
        while(!q.isEmpty() && fresh>0)
        {
            int size = q.size();
            for(int i=0;i<size;i++)
            {
                int[] val = q.remove();
                int row = val[0];
                int col = val[1];
                for(int d=0;d<4;d++)
                {
                    int r = row + dr[d];
                    int c = col + dc[d];
                    if(r>=0 && c>=0 && r<grid.length && c<grid[0].length && grid[r][c]==1)
                    {
                        grid[r][c] = 2;
                        fresh--;
                        q.offer(new int[]{r,c});
                    }
                }
            }
           min++;
        }
        if(fresh==0) return min;
        return -1;
    }
}