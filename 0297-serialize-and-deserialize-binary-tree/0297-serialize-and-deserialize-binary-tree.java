/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    static int idx = 0;
    public String serialize(TreeNode root){
        StringBuilder sb = new StringBuilder();
        preorder(root,sb);
        return sb.toString();

    }
    public void preorder(TreeNode root,StringBuilder sb){
        if(root==null){
            sb.append("#,");
            return;
        }
        sb.append(root.val).append(",");
        preorder(root.left,sb);
        preorder(root.right,sb);

    }

    public TreeNode deserialize(String data){
        String[] arr = data.split(",");
        idx = 0;
        return construct(arr);
        
    }
    public TreeNode construct(String[]arr){
        if(arr[idx].equals("#")){
            idx++;
            return null;
        }
        int val = Integer.parseInt(arr[idx]);
        TreeNode curr = new TreeNode(val);
        idx++;
        curr.left = construct(arr);
        curr.right = construct(arr);
        return curr;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));