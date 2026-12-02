class Solution {
    public int countKeyChanges(String s) {
        int cnt=0;
        for(int i=1;i<s.length();i++){
            int a=s.charAt(i-1)-'a';
            int b=s.charAt(i)-'a';
            if(Math.abs(a-b)==32 || Math.abs(a-b)==0){continue;}
            else{cnt++;}
        }
        return cnt;
    }
}