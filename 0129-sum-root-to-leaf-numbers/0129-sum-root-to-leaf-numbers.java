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
    public int sumNumbers(TreeNode root) {
        int[] ans=new int[1];
        int[] sum=new int[1];
        func(root,ans,sum);
        return ans[0];
    }
    public void func(TreeNode root,int[] ans,int[] sum){
        if(root==null){return;}
        sum[0]=sum[0]*10+root.val;
        if(root.left==null && root.right==null){
            ans[0]+=sum[0];
        }
        func(root.left,ans,sum);
        func(root.right,ans,sum);
        sum[0]=(sum[0]-root.val)/10;
    }
}