class Solution {
    public int countSpecialIntegers(int[] nums) {
        HashMap<Integer,List<Integer>> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.putIfAbsent(nums[i],new ArrayList<Integer>());
            map.get(nums[i]).add(i);
        }
        int cnt=0;
        for(int num:map.keySet()){
            List<Integer> list=map.get(num);
            if(list.size()!=3){continue;}
            if(list.get(1)-list.get(0)==list.get(2)-list.get(1)){cnt++;}
        }
        return cnt;
    }
}