class Solution {
    public int majorityElement(int[] nums) {
    int megarity = 0;
    int count = 0;
    for(int num: nums){
        if(count==0){
            megarity = num;
        }
        if(num==megarity){
            count++;
        }
        else{
            count--;
        }
    }
    return megarity;

}}