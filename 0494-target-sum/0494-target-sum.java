class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        int sum = 0;
        for(int num: nums) sum += num;

        if(Math.abs(target) > sum) return 0;
        if((sum + target) % 2 != 0) return 0;
        int s1 = (sum + target)/2;


        int t[][] = new int[n + 1][s1 + 1];

        t[0][0] = 1;

        for(int i = 1; i < n+1; i++){
            for(int j = 0; j < s1+1; j++){
                if(nums[i-1] <= j){
                    t[i][j] = t[i-1][j] + t[i-1][j - nums[i-1]];
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        return t[n][s1];
    }
}