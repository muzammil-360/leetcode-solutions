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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans=new ArrayList<>();
        func(root,ans,0);
        return ans;
    }
    public void func(TreeNode root,List<Integer> list,int depth){
        if(root==null){
            return;
        }
        if(list.size()==depth){list.add(root.val);}
        func(root.right,list,depth+1);
        func(root.left,list,depth+1);
    }
}