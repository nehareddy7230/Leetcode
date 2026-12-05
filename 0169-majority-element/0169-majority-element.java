class Solution {
    public int majorityElement(int[] nums) {
        int ans = 0;
        int n = nums.length;
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            if(!hm.containsKey(nums[i]))
            {
                hm.put(nums[i],1);
                if(hm.get(nums[i])>n/2)
                {
                    ans = nums[i];
                    break;
                }
            }
            else
            {   
                hm.put(nums[i],hm.get(nums[i])+1);
                int val = hm.get(nums[i]);
                if(val>n/2) 
                {
                    ans = nums[i];
                    break;
                }
            }
        }
        return ans;
    }
}