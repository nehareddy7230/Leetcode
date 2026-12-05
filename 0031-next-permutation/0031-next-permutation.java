class Solution 
{
    public void nextPermutation(int[] nums) {
        findpivot(nums,nums.length);
    }
    public void findpivot(int[] nums,int n)
    {
        int pivot = -1;
        for(int i=n-2;i>=0;i--)
        {
            if(nums[i]<nums[i+1])
            {
                pivot = i;
                break;
            }
        }
        if(pivot==-1)
        {
            reverse(nums,-1);
            return;
        }
        findgreater(nums,pivot);
    }
    public void findgreater(int[] nums,int idx)
    {
        int val = 0;
        for(int i=nums.length-1;i>idx;i--)
        {
            if(nums[i]>nums[idx])
            {
                val = i;
                break;
            }
        }
        swap(nums,val,idx);
    }
    public void swap(int[] nums,int idx,int pivot)
    {
        int temp = nums[idx];
        nums[idx] = nums[pivot];
        nums[pivot] = temp;
        reverse(nums,pivot);
    }
    public void reverse(int[] nums,int pivot)
    {
        int low = pivot+1;
        int high = nums.length-1;
        while(low<high)
        {
            int temp = nums[low];
            nums[low] = nums[high];
            nums[high] = temp;
            low++;
            high--;
        }
    }
}