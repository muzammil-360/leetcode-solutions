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
    public boolean isCousins(TreeNode root, int x, int y) {
        Map<Integer,Integer> map=new HashMap<>();
        int[] flag=new int[1];
        func(root,map,x,y,flag);
        if(root==null){return false;}
        if(x==y){return true;}
        if(flag[0]==1 && map.get(x)!=map.get(y)){return true;}
        return false;
    }
    public void func(TreeNode root,Map<Integer,Integer> map,int x,int y,int[] flag){
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int num=q.size();
            int var=0;
            for(int i=0;i<num;i++){
                if(q.peek().val==x || q.peek().val==y){var++;}
                TreeNode node=q.poll();
                if(node.left!=null){
                map.put(node.left.val,node.val);
                q.offer(node.left);
                }
                if(node.right!=null){
                map.put(node.right.val,node.val);
                q.offer(node.right);
                }
            }
            if(var==2){flag[0]=1;}
        }
    }
}