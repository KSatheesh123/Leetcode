class Solution {
    public int[] sortedSquares(int[] nums) {
      for(int i=0;i<nums.length;i++)
      {
        nums[i]=nums[i]*nums[i];
    }  
   /* int i=0;
    int j=nums.length-1;
    while(i<j)
    {
        if(nums[j]>nums[i])
        {
            int temp=nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
            j--;
        }
        else
        {
            i++;
        }
    }*/
    Arrays.sort(nums);
    return nums;
    }
}