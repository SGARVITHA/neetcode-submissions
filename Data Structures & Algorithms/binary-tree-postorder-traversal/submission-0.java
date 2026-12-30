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
    List<Integer> l=new ArrayList<>();
    public List<Integer> postorderTraversal(TreeNode root) {
        in(root,l);
        return l;
    }
    public void in(TreeNode root, List<Integer> l){
        if(root==null){
            return;
        }
        in(root.left,l);
        in(root.right,l);
        l.add(root.val);
    }
}