class Solution {
    public long countSubstrings(String s, char c) {
        long cnt=0;
        for(char ch:s.toCharArray()){
            if(ch==c){cnt++;}
        }
        long ans=(cnt*(cnt+1))/2;
        return ans;
    }
}