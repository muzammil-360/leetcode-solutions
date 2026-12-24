class Solution {
    public String sortVowels(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            if(checkVowels(ch)){
                map.put(ch,map.getOrDefault(ch,0)+1);
            }
        }
        List<Character> list=new ArrayList<>(map.keySet());
        list.sort((a,b)->{
            if(!map.get(a).equals(map.get(b))){
                return Integer.compare(map.get(b),map.get(a));
            }
            return Integer.compare(
                firstOccurence(s,a),firstOccurence(s,b)
            );
        });
        List<Character> arr=new ArrayList<>();
        for(int i=0;i<list.size();i++){
            int val=map.get(list.get(i));
            while(val>0){
                arr.add(list.get(i));
                val--;
            }
        }
        StringBuilder sb=new StringBuilder();
        int i=0;
        int j=0;
        while(i<s.length()){
            if(!checkVowels(s.charAt(i))){
                sb.append(s.charAt(i));
            }
            else{
                sb.append(arr.get(j));
                j++;
            }
            i++;
        }
        return sb.toString();
    }
    public boolean checkVowels(char ch){
        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){return true;}
        return false;
    }
    public int firstOccurence(String s,char ch){
        int i=0;
        while(i<s.length()){
            if(s.charAt(i)==ch){break;}
            i++;
        }
        return i;
    }
}