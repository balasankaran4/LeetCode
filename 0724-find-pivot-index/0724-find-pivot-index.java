class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        
        
        for(int mid = 0;mid <n;mid++){
        int left = 0;
        int right =0;    
            
            for(int i=0;i<mid;i++){
                left+=nums[i];
            }
            
            for(int i=mid+1;i<n;i++){
                right+=nums[i];
            }
           
            if(left==right){
                return mid;
            }
                    

        }
        return -1;
    
    }
}