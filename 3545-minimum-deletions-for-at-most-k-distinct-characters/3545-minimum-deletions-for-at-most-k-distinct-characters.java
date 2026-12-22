class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        List<Integer> list=new ArrayList<>();
        for(char ch:map.keySet()){
            list.add(map.get(ch));
        }
        Collections.sort(list);
        int val=list.size()-k;
        if(val<=0){return 0;}
        int ans=0;
        for(int i=0;i<list.size();i++){
            if(val==0){break;}
            ans+=list.get(i);
            val--;
        }
        return ans;
    }
}