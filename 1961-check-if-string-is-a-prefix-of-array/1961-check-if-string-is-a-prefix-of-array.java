class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j=0;
        for(int i=0;i<words.length;i++){
            String str=words[i];
            if(j+str.length()<=s.length() && str.equals(s.substring(j,j+str.length()))){
                j+=str.length();
            }
            else{
                if(j==s.length()){break;}
                else{return false;}
                }
        }
        if(j<s.length()){return false;}
        return true;
    }
}