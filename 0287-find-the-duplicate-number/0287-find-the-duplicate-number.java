class Solution {
    public int findDuplicate(int[] nums) {
        Set<Integer> hm=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            if(hm.contains(nums[i]))
            {
                return nums[i];
            }
            hm.add(nums[i]);
        }
        return 0;
    }
}