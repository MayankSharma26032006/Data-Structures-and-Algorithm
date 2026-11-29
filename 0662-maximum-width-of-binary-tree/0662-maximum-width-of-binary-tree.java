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

class Pair{
    TreeNode node;
    long idx;

    Pair(TreeNode node,long idx){
        this.node = node;
        this.idx = idx;
    }
}

class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root,0));

        int ans = 0;

        while(!q.isEmpty()){
            int size = q.size();
            long min = q.peek().idx;
            long first = 0;
            long last = 0;
            for(int i = 0;i<size;i++){
                Pair p = q.poll();
                long idx = p.idx - min;
                TreeNode curr = p.node;

                if(i==0)first = idx;
                if(i==size-1)last = idx;

                if(curr.left!=null){
                    q.add(new Pair(curr.left,idx*2));
                }
                if(curr.right!=null){
                    q.add(new Pair(curr.right,idx*2+1));
                }
            }

            ans = Math.max(ans,(int)(last-first+1));
        }

        return ans;
    }
}
