class Solution {
    public boolean isPowerOfThree(int n) {
         long i;
         for(i=3;i<n;){
        i=i*3;
    }
    if(i==n||n==1){
          return true;
    }
       
        else{
           return false;
        }
    }
}