class Solution 
{
    public int[][] updateMatrix(int[][] mat)
    {
        int[][] arr = new int[mat.length][mat[0].length];
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat[0].length;j++)
            {
                if(mat[i][j]==0)
                {
                    q.add(new int[] {i,j});
                    arr[i][j] = 0;
                }
                else
                {
                    arr[i][j] = -1;
                }
            }
        }
        int[] dr = {-1,0,0,1};
        int[] dc = {0,-1,1,0};
        while(!q.isEmpty())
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
                    if( r>=0 && c>=0 && r<mat.length && c<mat[0].length && arr[r][c]==-1)
                    {
                        arr[r][c] = arr[row][col] + 1;
                        q.add(new int[]{r,c});
                    }
                }
            }
        }
        return arr;
    }
}