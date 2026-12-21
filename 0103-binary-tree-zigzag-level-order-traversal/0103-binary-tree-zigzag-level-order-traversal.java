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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null){return ans;}
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        boolean flag=true;
        while(!q.isEmpty()){
            int it=q.size();
            List<Integer> temp=new ArrayList<>();
            for(int i=0;i<it;i++){
                if(q.peek().left!=null){q.offer(q.peek().left);}
                if(q.peek().right!=null){q.offer(q.peek().right);}
                if(flag){
                    temp.add(q.poll().val);
                }
                else{
                    temp.addLast(q.poll().val);
                }
            }
            if(flag){ans.add(temp);}
            else{
                Collections.reverse(temp);
                ans.add(temp);
            }
            flag=!flag;
        }
        return ans;
    }
}