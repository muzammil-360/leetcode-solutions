class Solution {
    public boolean isGoodArray(int[] nums) {
        int gcd=nums[0];
        for(int i=1;i<nums.length;i++){
            gcd=GCD(gcd,nums[i]);
        }
        return gcd==1;
    }
    public int GCD(int a,int b){
        if(b==0){return a;}
        return GCD(b,a%b);
    }
}