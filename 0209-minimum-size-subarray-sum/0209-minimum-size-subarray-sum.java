class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int j=0;
        int min = Integer.MAX_VALUE;
        int sum=0;
        int i=0;
        while(j<nums.length && i<nums.length)
        {
            while(j<nums.length && sum<target)
            {
                sum = sum + nums[j];
                j++;
            }
            while(sum>=target)
            {
                    min = Math.min(min,j-i);
                    sum = sum - nums[i];
                    i = i + 1;
            }
        }
        if(min==Integer.MAX_VALUE) return 0;
        return min;
    }
}