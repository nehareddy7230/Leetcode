class Solution {
    public void rotate(int[] nums, int k) {
         k = k%nums.length;
        reversearr(nums,0,nums.length-1);
        reversearr(nums,0,k-1);
        reversearr(nums,k,nums.length-1);
    }
    public void reversearr(int[] nums,int x,int y)
    {
        int left = x;
        int right = y;
        while(left<right)
        {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
}