/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        func(root,ans,temp,targetSum);
        return ans;
    }
    public void func(TreeNode root,List<List<Integer>> ans,List<Integer> temp,int targetSum){
        if(root==null){return;}
        targetSum-=root.val;
        temp.add(root.val);
        if(root.left==null && root.right==null){
            if(targetSum==0){ans.add(new ArrayList<>(temp));}
        }
        func(root.left,ans,temp,targetSum);
        func(root.right,ans,temp,targetSum);
        targetSum+=root.val;
        temp.remove(temp.size()-1);
    }
}