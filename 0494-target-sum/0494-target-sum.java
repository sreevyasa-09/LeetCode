class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        int sum = 0; 
        for(int i = 0; i < n; i++){
            sum += nums[i];
        }
        if(Math.abs(target) > sum || (sum + target)%2 != 0) return 0;
        int subset = (sum + target)/2;
        int t[][] = new int[n + 1][subset + 1];

        for(int i = 0; i < n + 1; i++){
            for(int j = 0; j < subset + 1; j++){
                if(i == 0) t[i][j] = 0;
                if(j == 0) t[i][j] = 1;
            }
        }
        for(int i = 1; i < n + 1; i++){
            for(int j = 0; j < subset + 1; j++){
                if(nums[i - 1] <= j){
                    t[i][j] = t[i - 1][j] + t[i - 1][j - nums[i - 1]];
                }else{
                    t[i][j] = t[i - 1][j];
                }
            }
        }
        return t[n][subset];
    }
}