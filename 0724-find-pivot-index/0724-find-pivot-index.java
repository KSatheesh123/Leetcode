class Solution {
    public int pivotIndex(int[] nums) {
        int t=0;
    for(int i:nums)
    {
        t=t+i;
    }
    int ls=0;
    for(int i=0;i<nums.length;i++)
    {
        if(ls==t-ls-nums[i])
        {
            return i;
        }
        ls=ls+nums[i];
    }
    return -1;
    }
}