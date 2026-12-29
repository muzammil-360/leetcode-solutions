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
    public int amountOfTime(TreeNode root, int start) {
        Map<TreeNode,TreeNode> parent=new HashMap<>();
        TreeNode target=parent_Map(root,parent,start);
        Queue<TreeNode> q=new LinkedList<>();
        Set<TreeNode> visited=new HashSet<>();
        q.offer(target);
        visited.add(target);
        int ans=0;
        while(!q.isEmpty()){
            int num=q.size();
            boolean flag=false;
            for(int i=0;i<num;i++){
                TreeNode node=q.poll();
                if(node==null){continue;}
                TreeNode[] arr={node.left,node.right,parent.get(node)};
                for(TreeNode next:arr){
                    if(next!=null && visited.add(next)){
                        q.offer(next);
                        flag=true;
                    }
                }
            }
            if(flag){ans++;}
        }
        return ans;
    }
    public TreeNode parent_Map(TreeNode root,Map<TreeNode,TreeNode> parent,int start){
        TreeNode target=null;
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode node=q.poll();
            if(node.val==start){target=node;}
            if(node.left!=null){
                parent.put(node.left,node);
                q.offer(node.left);
            }
            if(node.right!=null){
                parent.put(node.right,node);
                q.offer(node.right);
            }
        }
        return target;
    }
}