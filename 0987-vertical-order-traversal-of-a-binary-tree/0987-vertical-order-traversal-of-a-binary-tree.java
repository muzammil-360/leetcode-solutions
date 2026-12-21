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

class Tuple{
    TreeNode node;
    int col;
    int level;
    Tuple(TreeNode node,int col,int level){
        this.node=node;
        this.col=col;
        this.level=level;
    }
}
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        TreeMap<Integer,TreeMap<Integer,PriorityQueue<Integer>>> map=new TreeMap<>();
        Queue<Tuple> q=new LinkedList<>();
        q.offer(new Tuple(root,0,0));
        while(!q.isEmpty()){
            Tuple t=q.poll();
            TreeNode node=t.node;
            int col=t.col;
            int level=t.level;

            map.putIfAbsent(col,new TreeMap<>());
            map.get(col).putIfAbsent(level,new PriorityQueue<>());
            map.get(col).get(level).offer(node.val);

            if(node.left!=null){
                q.offer(new Tuple(node.left,col-1,level+1));
            }
            if(node.right!=null){
                q.offer(new Tuple(node.right,col+1,level+1));
            }
        }

        List<List<Integer>> ans=new ArrayList<>();
        for(TreeMap<Integer,PriorityQueue<Integer>> levels:map.values()){
            List<Integer> temp=new ArrayList<>();
            for(PriorityQueue<Integer> pq:levels.values()){
                while(!pq.isEmpty()){
                    temp.add(pq.poll());
                }
            }
            ans.add(temp);
        }
        return ans;        
    }
}