class Solution 
{
    public int[] twoSum(int[] nums, int target) 
    {
      int n=nums.length;
      for(int i=1;i<n;i++)
        {
            for(int j=i;j<n;j++)
            if(nums[j]+nums[j-1]==target)
            return new int[]{j-1,j};
        } 
        return new int[]{0,0};
    }
}