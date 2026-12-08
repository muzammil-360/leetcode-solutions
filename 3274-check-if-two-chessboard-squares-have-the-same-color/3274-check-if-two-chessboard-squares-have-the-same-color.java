class Solution {
    public boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        int val1=coordinate1.charAt(0)-'a'+coordinate1.charAt(1)-'0';
        int val2=coordinate2.charAt(0)-'a'+coordinate2.charAt(1)-'0';
        if((val1%2==0 && val2%2==0) || (val1%2==1 && val2%2==1)){return true;}
        return false;
    }
}