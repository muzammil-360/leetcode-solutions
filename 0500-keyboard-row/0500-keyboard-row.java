class Solution {
    public String[] findWords(String[] words) {
        HashSet<Character> set1=new HashSet<>();
        String s1="qwertyuiop";
        for(char ch:s1.toCharArray()){
            set1.add(ch);
        }
        HashSet<Character> set2=new HashSet<>();
        String s2="asdfghjkl";
        for(char ch:s2.toCharArray()){
            set2.add(ch);
        }
        HashSet<Character> set3=new HashSet<>();
        String s3="zxcvbnm";
        for(char ch:s3.toCharArray()){
            set3.add(ch);
        }
        List<String> list=new ArrayList<>();
        for(int j=0;j<words.length;j++){
            String s=words[j].toLowerCase();
            boolean b=true;
            char first = s.charAt(0);

            HashSet<Character> set;

            if (set1.contains(first)) {
                set = set1;
            } else if (set2.contains(first)) {
                set = set2;
            } else {
                set = set3;
            }

            for (int i = 0; i < s.length(); i++) {
                if (!set.contains(s.charAt(i))) {
                    b = false;
                    break;
                }
            }
            if(b){list.add(words[j]);}
        }
        String[] str=new String[list.size()];
        for(int i=0;i<list.size();i++){
            str[i]=list.get(i);
        }
        return str;
    }
}