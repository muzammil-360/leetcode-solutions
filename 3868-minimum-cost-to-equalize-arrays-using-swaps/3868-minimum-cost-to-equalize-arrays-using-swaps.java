class Solution {
    public int minCost(int[] nums1, int[] nums2) {
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums1){
            set.add(num);
        }
        for(int num:nums2){
            set.add(num);
        }
        HashMap<Integer,Integer> map1=new HashMap<>();
        for(int num:nums1){
            map1.put(num,map1.getOrDefault(num,0)+1);
        }
        HashMap<Integer,Integer> map2=new HashMap<>();
        for(int num:nums2){
            map2.put(num,map2.getOrDefault(num,0)+1);
        }
        int sum=0;
        for(int num:set){
            int a=0;
            if(map1.containsKey(num)){a+=map1.get(num);}
            int b=0;
            if(map2.containsKey(num)){b+=map2.get(num);}
            if((a+b)%2==1){return -1;}
            sum+=Math.abs((a-b));
        }
        return sum/4;
    }
} 