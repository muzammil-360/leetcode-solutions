class Solution {
    public int minimumLength(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int ans=0;
        for(char ch:map.keySet()){
            int x=map.get(ch);

            // while(x>=3){
            //     x-=2;
            // }
            // ans+=x;

            if(x>=3){
                if(x%2==0){ans+=2;}
                else{ans+=1;}
            }
            else{
                ans+=x;
            }
        }
        return ans;
    }
}