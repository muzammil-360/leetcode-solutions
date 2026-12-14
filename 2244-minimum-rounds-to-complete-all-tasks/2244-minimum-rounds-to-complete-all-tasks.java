class Solution {
    public int minimumRounds(int[] tasks) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:tasks){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int ans=0;
        for(int num:map.keySet()){
            if(map.get(num)==1){return -1;}
            else{
                if(map.get(num)<=3){ans++;}
                else{
                    int x=map.get(num);
                    while(x>3){
                        ans++;
                        x-=3;
                    }
                    if(x!=0){ans++;}
                }
            }
        }
        return ans;
    }
}