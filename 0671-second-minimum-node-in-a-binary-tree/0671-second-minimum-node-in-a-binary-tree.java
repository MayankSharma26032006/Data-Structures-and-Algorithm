class Solution {
    int min;
    int smin = Integer.MAX_VALUE;
    boolean found = false;
    public int findSecondMinimumValue(TreeNode root) {
        min = root.val;
        dfs(root);
        return found?smin : -1;
    }

    public void dfs(TreeNode root) {
        if(root == null) return;
        if(root.val > min) {
            smin = Math.min(smin,root.val);
            found = true;
            return;
        }
        dfs(root.left);
        dfs(root.right);
    }
}