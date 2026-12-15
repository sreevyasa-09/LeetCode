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
        List<List<Integer>> res = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        boolean leftToRight = true;

        if(root == null) return res;
        q.add(root);

        while(!q.isEmpty()){
            int levelsize = q.size();
            List<Integer> l1 = new ArrayList<>();
            
            for(int i = 0; i < levelsize; i++){
                TreeNode curr = q.poll();

                if (leftToRight) {
                    l1.add(curr.val);
                } else {
                    l1.add(0, curr.val);
                }
                if (curr.left != null) q.add(curr.left);
                if (curr.right != null) q.add(curr.right);
            }
            res.add(l1);
            leftToRight = !leftToRight;
        }
        return res;
    }
}