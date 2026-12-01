class Solution {
    public int[] missingRolls(int[] rolls, int mean, int n) {
        int m=rolls.length;
        int sum=0;
        for(int num:rolls){
            sum+=num;
        }
        int val=((m+n)*mean)-sum;
        if(val<n || val>n*6){return new int[]{};}
        int remainder=val%n;
        int div=val/n;
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            ans[i]=div;
            if(i<remainder){
                ans[i]++;
            }
        }
        return ans;
    }
}