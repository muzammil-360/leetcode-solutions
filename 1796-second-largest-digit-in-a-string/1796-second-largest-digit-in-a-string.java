class Solution {
    public int secondHighest(String s) {
        int l=Integer.MIN_VALUE;
        int sl=Integer.MIN_VALUE;
        int i=0;
        while(i<s.length()){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                if(s.charAt(i)-'0'>l){
                    sl=l;
                    l=s.charAt(i)-'0';
                }
                else if(s.charAt(i)-'0'>sl && s.charAt(i)-'0'<l){
                    sl=s.charAt(i)-'0';
                }
            }
            i++;
        }
        if(sl==Integer.MIN_VALUE){return -1;}
        return sl;
    }
}