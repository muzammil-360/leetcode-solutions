class Solution {
    public int maxProduct(String[] words) {
        int len=0;
        for(int i=0;i<words.length;i++){
            String str1=words[i];
            HashSet<Character> set=new HashSet<>();
            for(char ch:str1.toCharArray()){
                set.add(ch);
            }
            for(int j=i+1;j<words.length;j++){
                String str2=words[j];
                boolean flag=true;
                for(char ch:str2.toCharArray()){
                if(set.contains(ch)){flag=false;break;}
            }
            if(flag){len=Math.max(len,str1.length()*str2.length());}
            }
        }
        return len;
    }
}