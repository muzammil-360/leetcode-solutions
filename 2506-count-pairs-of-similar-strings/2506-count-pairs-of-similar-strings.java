class Solution {
    public int similarPairs(String[] words) {
        int ans=0;
        for(int i=0;i<words.length;i++){
            for(int j=i+1;j<words.length;j++){
                if(func(words[i],words[j])){ans++;}
            }
        }
        return ans;
    }
    public boolean func(String a,String b){
        int[] freq1=new int[26];
        int[] freq2=new int[26];
        for(char ch:a.toCharArray()){freq1[ch-'a']++;}
        for(char ch:b.toCharArray()){freq2[ch-'a']++;}
        for(int i=0;i<26;i++){
            if( (freq1[i]!=0 && freq2[i]==0) || (freq2[i]!=0 && freq1[i]==0) ){
                return false;
            }
        }
        return true;
    }
}