class Solution {
    public int countPrefixes(String[] words, String s) {
        int ans=0;
        for(int i=0;i<words.length;i++){
            String str=words[i];
            if(str.length()<=s.length() && str.equals(s.substring(0,str.length()))){ans++;}
        }
        return ans;
    }
}