class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int windowsum = 0, max = 0;
        for(int i = 0; i < k; i++){
            windowsum += nums[i];
        }
        max = windowsum;

        for(int i = k; i < n; i++){
            windowsum += nums[i] - nums[i - k];
            max = Math.max(max, windowsum);
        }

        return (double)max/k;
    }
}