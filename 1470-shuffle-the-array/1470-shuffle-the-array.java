class Solution {
    public int[] shuffle(int[] nums, int n) {
      int solution [] = new int[nums.length];
      int k = n;
      for(int i=0;i<nums.length;i++){
       if(i%2==0){
        solution[i] = nums[i/2];
       }
       else{
        solution[i] = nums[k];
        k+=1;
      }
      }
      return solution;  
    }
}