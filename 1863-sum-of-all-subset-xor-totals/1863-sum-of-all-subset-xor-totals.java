class Solution {
    public int subsetXORSum(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> list=new ArrayList<>();
        solve(0,nums,list,ans);
        int sum = 0;
        for (int i = 0; i < ans.size(); i++) {
            int xor = 0;
            for (int j = 0; j < ans.get(i).size(); j++) {
                xor ^= ans.get(i).get(j);
            }
            sum += xor;
        }
        return sum;
    }
    private void solve(int ind,int[] nums,List<Integer> list,List<List<Integer>> ans){
        if(ind==nums.length){
            ans.add(new ArrayList<>(list));
            return ;
        }
        list.add(nums[ind]);
        solve(ind+1,nums,list,ans);
        list.remove(list.size()-1);
        solve(ind+1,nums,list,ans);
    }
}