class Solution {
    public int arrangeCoins(int n) {
        int temp=1;
        while(n>0){
            temp++;
            n-=temp;
        }
        return temp-1;
    }
}