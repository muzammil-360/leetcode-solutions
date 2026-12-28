/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        // List<TreeNode> l1=new ArrayList<>();
        // func(root,l1,p);
        // List<TreeNode> l2=new ArrayList<>();
        // func(root,l2,q);
        // TreeNode ans=null;
        // int i=0;
        // while(i<l1.size() && i<l2.size()){
        //     if(l1.get(i)==l2.get(i)){ans=l1.get(i);}
        //     else{break;}
        //     i++;
        // }
        // return ans;

        if(root==null || root==p || root==q){return root;}
        TreeNode left=lowestCommonAncestor(root.left,p,q);
        TreeNode right=lowestCommonAncestor(root.right,p,q);
        if(left==null){return right;}
        else if(right==null){return left;}
        else {return root;}
    }
    // public boolean func(TreeNode root,List<TreeNode> ans,TreeNode x){
    //     if(root==null){return false;}
    //     ans.add(root);
    //     if(root==x){return true;}
    //     if (func(root.left,ans,x) || func(root.right,ans,x) ){return true;}
    //     ans.remove(ans.size()-1);
    //     return false;
    // }
}