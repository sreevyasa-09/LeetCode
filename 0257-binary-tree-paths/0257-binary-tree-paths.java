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
    List<String> list = new ArrayList<>();
    String path = "";
    public List<String> binaryTreePaths(TreeNode root) {
        if(root == null) return list;
        path += root.val;
        if(root.right == null && root.left == null){
            list.add(path);
            return list;
        }
        path += "->";

        String temp = path;
        binaryTreePaths(root.left);
        path = temp;
        binaryTreePaths(root.right);
        return list;
    }
}