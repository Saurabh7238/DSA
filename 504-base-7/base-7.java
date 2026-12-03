class Solution {
    public String convertToBase7(int num) {
        // if(num==0 )return "0";
        // boolean isNegative=num<0;
        // if(isNegative) num=-num;
        // String ans="";
        // while(num>0){
        //    int output=num%7;
        //     ans=String.valueOf(output)+ans;
        //     num=num/7;
        // }
        // if(isNegative)ans="-"+ans;
        // return ans;
         return Integer.toString(num,7); 
    }
}