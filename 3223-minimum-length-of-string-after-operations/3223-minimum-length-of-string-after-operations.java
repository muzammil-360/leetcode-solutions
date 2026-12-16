class Solution {
    public int minimumLength(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int ans=0;
        for(char ch:map.keySet()){
            int x=map.get(ch);
            while(x>=3){
                x-=2;
            }
            ans+=x;
        }
        return ans;
    }
}