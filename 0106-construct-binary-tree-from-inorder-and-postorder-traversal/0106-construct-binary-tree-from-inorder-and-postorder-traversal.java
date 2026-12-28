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
        return construct(inorder,0,inorder.length-1,postorder,0,postorder.length-1);
    }
    public TreeNode construct(int[]inorder,int inLow,int inHigh,int[]postorder,int postLow,int postHigh){
        if(inLow>inHigh || postLow>postHigh)return null;
        TreeNode root = new TreeNode(postorder[postHigh]);
        int idx = inLow;
        for(int i = inLow;i<=inHigh;i++){
            if(inorder[i]==postorder[postHigh]){
                idx = i;
                break;
            }
        }
        int leftSize = idx-inLow;
        root.left = construct(inorder,inLow,idx-1,postorder,postLow,postLow+leftSize-1);
        root.right = construct(inorder,idx+1,inHigh,postorder,postLow+leftSize,postHigh-1);
        return root;
    }
}