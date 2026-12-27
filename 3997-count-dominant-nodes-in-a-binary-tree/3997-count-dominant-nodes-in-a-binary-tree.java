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
    public int countDominantNodes(TreeNode root) {
        int[] cnt=new int[1];
        func(root,cnt);
        return cnt[0];
    }
    public int func(TreeNode root,int[] cnt){
        if(root==null){return 0;}
        int left=func(root.left,cnt);
        int right=func(root.right,cnt);
        if(root.val>=Math.max(left,right)){
            cnt[0]++;
        }
        return Math.max(root.val,Math.max(left,right));
    }
}