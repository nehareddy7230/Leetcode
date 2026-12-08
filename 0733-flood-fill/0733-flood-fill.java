class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int val = image[sr][sc];
        if(val==color)
        {
            return image;
        }
        dfs(image,sr,sc,color,val);
        return image;
    }
    public void dfs(int[][] image,int r,int c,int color,int val)
    {
        if(r<0 || c<0 || c>=image[0].length || r>=image.length)
        {
            return;
        }
        if(image[r][c]!= val) return;
        image[r][c] = color;
        dfs(image,r-1,c,color,val);
        dfs(image,r+1,c,color,val);
        dfs(image,r,c-1,color,val);
        dfs(image,r,c+1,color,val);
    }
}