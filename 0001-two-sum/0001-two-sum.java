class Solution {
    public int[] twoSum(int[] nums, int target) {
            int[] twoSum=new int[2];
           int  Size=nums.length;
          for(int i=0;i<Size;i++){
            for(int j=i+1;j<Size;j++){
            if(nums[i]+nums[j]==target){
                   twoSum[0]=i;
                   twoSum[1]=j;
            }
    }
}
             return twoSum;
    }
}