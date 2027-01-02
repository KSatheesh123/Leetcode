class Solution {
    public int[] leftRightDifference(int[] nums) {
    int l=0;
    int r=0;
        for(int num:nums){
            r+=num;
        }
        int res[]=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            r-=nums[i];
            res[i]=Math.abs(l-r);
            l+=nums[i];
        }
        return res;
        
    }
}