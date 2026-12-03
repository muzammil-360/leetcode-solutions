class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        List<Integer> list=new ArrayList<>();
        for(int num:map.keySet()){
            list.add(map.get(num));
        }
        Collections.sort(list);
        if(k==0){return list.size();}
        for(int i=0;i<list.size();i++){
            if(k<list.get(i)){return list.size()-i;}
            else{k-=list.get(i);}
        }
        return 0;
    }
}