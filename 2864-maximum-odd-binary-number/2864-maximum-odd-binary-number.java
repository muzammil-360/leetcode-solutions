class Solution {
    public String maximumOddBinaryNumber(String s) {
        int cnt=0;
        for(int i=0;i<s.length();i++){
           if(s.charAt(i)=='1'){cnt++;}
        }
        cnt-=1;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i==s.length()-1){sb.append('1');break;}
            if(cnt>0){sb.append('1');cnt--;}
            else{
                sb.append('0');
            }
        }
        return sb.toString();
    }
}