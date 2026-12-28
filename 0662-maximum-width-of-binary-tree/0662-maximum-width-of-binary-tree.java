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
 class Pair {
    TreeNode node;
    int ind;
    Pair(TreeNode node,int ind){
        this.node=node;
        this.ind=ind;
    }
 }
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        if(root==null){return 0;}
        int ans=0;
        Queue<Pair> q=new LinkedList<>();
        q.offer(new Pair(root,0));
        while(!q.isEmpty()){
            int val=q.size();
            int first=0;
            int last=0;
            int mini=q.peek().ind;
            for(int i=0;i<val;i++){
                int curr=q.peek().ind-mini;
                TreeNode node=q.peek().node;
                q.poll();
                if(i==0){first=curr;}
                if(i==val-1){last=curr;}
                if(node.left!=null){q.offer(new Pair(node.left,2*curr+1));}
                if(node.right!=null){q.offer(new Pair(node.right,2*curr+2));}
                ans=Math.max(ans,last-first+1);
            }
        }
        return ans;
    }
}