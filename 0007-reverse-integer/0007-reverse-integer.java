class Solution {
    public int reverse(int x) {
         int j=0;
         int y;
        while(x!=0){
          y=x%10;
          if((j>214748364) ||(j==214748364) && (y>7))return 0;
          if((j<-214748364) ||(j==-214748364) && (y<-8))return 0;
          j=j*10+y;
          x=x/10;
        }
        return j;
        }
    }

