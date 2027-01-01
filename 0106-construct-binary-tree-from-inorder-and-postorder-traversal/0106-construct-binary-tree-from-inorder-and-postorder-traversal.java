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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if(inorder==null || postorder==null || postorder.length!=inorder.length){return null;}
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return func(postorder,0,postorder.length-1,0,inorder.length-1,map);
    }
    public TreeNode func(int[] postorder,int postStart,int postEnd,int inStart,int inEnd,HashMap<Integer,Integer> map){
        if(postStart>postEnd || inStart>inEnd){return null;}
        TreeNode root=new TreeNode(postorder[postEnd]);
        int inRoot=map.get(root.val);
        int numsLeft=inRoot-inStart;
        root.left=func(postorder,postStart,postStart+numsLeft-1,inStart,inRoot-1,map);
        root.right=func(postorder,postStart+numsLeft,postEnd-1,inRoot+1,inEnd,map);
        return root;
    }
}