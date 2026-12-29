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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        func(root,ans,sb);
        return ans; 
    }
    public void func(TreeNode root,List<String> ans,StringBuilder sb){
        if(root==null){return;}
        int length=sb.length();
        if(sb.length()==0){sb.append(root.val);}
        else{
            sb.append("->").append(root.val);
        }

        if(root.left==null && root.right==null){
            ans.add(sb.toString());
        }
        func(root.left,ans,sb);
        func(root.right,ans,sb);
        sb.setLength(length);
    }
}