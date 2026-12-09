
class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        return meth(nums, 0, nums.length - 1);
    }

    public TreeNode meth(int[] nums, int left, int right) {

        if (left > right) return null;

        int mid = left + (right - left) / 2;

        TreeNode root = new TreeNode(nums[mid]);

        root.left = meth(nums, left, mid - 1);

        root.right = meth(nums, mid + 1, right);

        return root;
    }
}
