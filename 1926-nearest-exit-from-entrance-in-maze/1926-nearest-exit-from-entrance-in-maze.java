class Solution 
{
    public int nearestExit(char[][] maze, int[] entrance)
    {
        int ans = Integer.MAX_VALUE;
        Queue<int[]> q = new LinkedList<>();
        int m = maze.length;
        int n = maze[0].length;
        q.offer(new int[]{entrance[0],entrance[1]});
        maze[entrance[0]][entrance[1]] = '+';
        int[] dx = {-1,0,0,1};
        int[] dy = { 0,-1,1,0};
        int cnt = 0;
        while(!q.isEmpty())
        {
            cnt++;
            int size = q.size();
            for(int i=0;i<size;i++)
            {
                int[] arr = q.remove();
                int r = arr[0];
                int c = arr[1];
                for(int d=0;d<4;d++)
                {
                    int row = r + dx[d];
                    int col = c + dy[d];
                    if(row>=0 && col>=0 && row<m && col<n && maze[row][col]=='.')
                    {
                        q.offer(new int[]{row,col});
                        maze[row][col] = '+';
                        if(row==0 || col==0 || row==m-1 || col==n-1)
                       {
                        ans = Math.min(ans,cnt);
                       }
                    } 
                }
            }
        }
        if(ans==Integer.MAX_VALUE) return -1;
        return ans;        
    }
}