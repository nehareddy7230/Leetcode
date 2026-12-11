class Solution 
{
    public int shortestPathBinaryMatrix(int[][] grid)
    {
        Queue<int[]> q = new LinkedList<>();
        int m = grid.length;
        int n = grid[0].length;
        int[][] mat = new int[m][n];
        mat[0][0] = 1;
        if(grid[0][0]==1 || grid[m-1][n-1]==1) return -1;
        int dist = 0;
        q.offer(new int[]{0,0});
        int[] dx = {-1,-1,-1,0,0,1,1,1};
        int[] dy = {-1,0,1,-1,1,-1,0,1};
        while(!q.isEmpty())
        {
            int size = q.size();
            dist++;
            for(int i=0;i<size;i++)
            {
               int[] arr = q.remove();
               int row = arr[0];
               int col = arr[1];
               if(row==m-1 && col==n-1) return dist;
               for(int j=0;j<8;j++)
               {
                 int r = row + dx[j];
                 int c = col + dy[j];
                 if(r>=0 && c>=0 && r<m && c<n && grid[r][c] ==0 && mat[r][c]==0)
                 {
                    mat[r][c] =1;
                    q.offer(new int[]{r,c});
                 }
               }
            }
        }
        return -1;
    }
}