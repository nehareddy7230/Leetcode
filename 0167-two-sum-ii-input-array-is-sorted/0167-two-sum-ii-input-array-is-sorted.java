class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        int idx1 = 0;
        int idx2 = 0;
        for(int i=0;i<numbers.length;i++)
        {
            if(!hm.containsKey(target-numbers[i]))
            {
                hm.put(numbers[i],i+1);
            }
            else
            {
                idx1 = i+1;
                idx2 = hm.get(target-numbers[i]);
            }
        }
        return new int[]{idx2,idx1};
    }
}