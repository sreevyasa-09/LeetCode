class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;
        int sum = 0;
        for(int i = 0; i < n; i++){
            sum += stones[i];
        }
        int target = sum/2;
        boolean t[][] = new boolean[n + 1][target + 1];
        for(int i = 0; i < n + 1; i++){
            for(int j = 0; j < target + 1; j++){
                if(i == 0) t[i][j] = false;
                if(j == 0) t[i][j] = true;
            }
        }
        for(int i = 1; i < n+1; i++){
            for(int j = 1; j < target + 1; j++){
                if(stones[i - 1] <= j){
                    t[i][j] = (t[i-1][j-stones[i-1]] || t[i-1][j]);
                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        int ans = Integer.MAX_VALUE;
        for(int j = target; j >= 0; j--){
            if(t[n][j]){
                ans = Math.min(ans, Math.abs(sum - 2*j));
                break;
            }
        }
        return ans;
    }
}