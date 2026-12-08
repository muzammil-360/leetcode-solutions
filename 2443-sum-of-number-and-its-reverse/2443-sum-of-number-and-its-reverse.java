class Solution {
    public boolean sumOfNumberAndReverse(int num) {
        for(int i=0;i<=num;i++){
            int val1=i;
            String str=String.valueOf(i);
            String str_rev = new StringBuilder(str).reverse().toString();
            int val2=Integer.parseInt(str_rev);
            if(val1+val2==num){return true;}
        }
        return false;
    }
}