class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int currMax = 0, maxSum = 0;
        int currMin = 0, minSum = 0;

        for (int x : nums) {
            // 1. Maximum subarray sum ke liye
            currMax = Math.max(x, currMax + x);
            maxSum = Math.max(maxSum, currMax);

            // 2. Minimum (most negative) subarray sum ke liye
            currMin = Math.min(x, currMin + x);
            minSum = Math.min(minSum, currMin);
        }

        // 3. Dono mein se jiska absolute magnitude bada hai, wahi answer
        return Math.max(maxSum, Math.abs(minSum));
    }
}