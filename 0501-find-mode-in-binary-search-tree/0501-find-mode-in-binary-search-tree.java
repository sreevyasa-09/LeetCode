
class Solution {

    List<Integer> ans = new ArrayList<>();

    Integer prev = null;
    int freq = 0;
    int maxFreq = 0;

    public int[] findMode(TreeNode root) {

        inorder(root);

        int[] res = new int[ans.size()];

        for (int i = 0; i < ans.size(); i++) {
            res[i] = ans.get(i);
        }

        return res;
    }

    public void inorder(TreeNode root) {

        if (root == null) return;

        inorder(root.left);

        if (prev != null && prev == root.val) {
            freq++;
        }
        else {
            freq = 1;
        }

        if (freq > maxFreq) {
            maxFreq = freq;
            ans.clear();
            ans.add(root.val);
        }
        else if (freq == maxFreq) {
            ans.add(root.val);
        }

        prev = root.val;

        inorder(root.right);
    }
}
