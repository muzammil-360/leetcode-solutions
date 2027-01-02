class Solution {
    public String removeDigit(String number, char digit) {
        int ind=0;
        int i=0;
        while(i<number.length()){
            if(number.charAt(i)==digit){
                ind=i;
                if(i+1<number.length() && digit<number.charAt(i+1)){break;}
            }
            i++;
        }
        String str=number.substring(0,ind)+number.substring(ind+1);
        return str;
    }
}