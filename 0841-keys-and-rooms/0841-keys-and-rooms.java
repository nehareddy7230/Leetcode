class Solution {
    static int c;
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        c = 0;
        int n = rooms.size();
        boolean[] visited = new boolean[n];
        dfs(visited,rooms,0);
        return c==n;
    }
    public void dfs(boolean[] visited,List<List<Integer>> rooms,int i)
    {
        visited[i] = true;
        c++;
        for(int j : rooms.get(i))
        {
            if(!visited[j])
            {
                dfs(visited,rooms,j);
            }
        }
    }
}