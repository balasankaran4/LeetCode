class Solution {
    public boolean isPalindrome(int x) {
    if(x>=0){    
    int j=x;
    int i;
    int rev= 0;
    while(x!=0){
        i=x%10;
        rev=rev*10+i;
        x=x/10;
        
    }
    if(rev==j){
        return true;
    }
    else{
        return false;
    } 
    }
    else{
        return false;
    }
    }
}