class Solution {
    public int[] decrypt(int[] nums, int k) {
        int[] res = new int[nums.length];
        int n = nums.length;
        for(int i = 0; i < nums.length; i++){
            if(k < 0){
                int ws = 0;
                for(int j = 1; j <= -k; j++){
                    ws += nums[(i - j + n)%n];
                }
                res[i] = ws;
            }

            if(k == 0) {
                res[i] = 0;
            }

            if(k > 0){
                int ws = 0;
                for(int j =1; j <= k; j++){
                    ws += nums[(i + j) % n];
                }
                res[i] = ws;
            }
        }
        return res;
    }
}