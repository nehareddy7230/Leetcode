class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        int start = intervals[0][0];
        int end = intervals[0][1];
        int[][] arr = new int[intervals.length][2];
        int idx = 0;
        for(int i=1;i<intervals.length;i++)
        {
            if(intervals[i][0]<=end)
            {
                end = Math.max(end,intervals[i][1]);
            }
            else
            {
                arr[idx][0] = start;
                arr[idx][1] = end;
                idx++;
                start = intervals[i][0];
                end = intervals[i][1];
            }
        }
        arr[idx][0] = start;
        arr[idx][1] = end;
        return Arrays.copyOf(arr,idx+1);
    }
}