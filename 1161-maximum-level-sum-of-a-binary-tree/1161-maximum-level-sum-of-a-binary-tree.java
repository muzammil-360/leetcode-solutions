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
    public int maxLevelSum(TreeNode root) {
        int level=0;
        int ans=0;
        int max=Integer.MIN_VALUE;
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            level++;
            int sum=0;
            int num=q.size();
            for(int i=0;i<num;i++){
                TreeNode node=q.poll();
                if(node.left!=null){q.offer(node.left);}
                if(node.right!=null){q.offer(node.right);}
                sum+=node.val;
            }
            if(sum>max){
                ans=level;
                max=sum;
            }
        }
        return ans;
    }
}
    
