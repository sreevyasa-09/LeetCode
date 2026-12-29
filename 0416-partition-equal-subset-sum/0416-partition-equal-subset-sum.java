class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;

        for(int num: nums){
            sum += num;
        }
        if(sum%2 != 0) return false;
        int target = sum/2;

        Boolean[][] t = new Boolean[n + 1][target + 1];

        return DP(nums, n, target, t);
    }
    public boolean DP(int[] nums, int n, int target, Boolean[][] t){
        if(target == 0) return true;
        if(n == 0) return false;

        if (t[n][target] != null) return t[n][target];

        if(nums[n - 1] <= target){
            boolean include = DP(nums, n - 1, target - nums[n - 1], t);
            boolean skip = DP(nums, n - 1, target, t);
            t[n][target] = include || skip;
        }else{
            t[n][target] = DP(nums, n -1, target, t);
        }
        return t[n][target];
    }
}