class Solution {
    static final int MOD=1337;
    public int superPow(int a, int[] b){
        int result=1;
        a%=MOD;
        for(int digit:b){
            result=pow(result,10)*pow(a,digit)%MOD;
        }
        return result;
    }

    private int pow(int a,int k){
        int result=1;
        a%=MOD;
        while(k>0){
            if((k&1)==1){
                result=(result*a)%MOD;
            }
            a=(a*a)%MOD;
            k >>= 1;
        }
        return result;
    }
}