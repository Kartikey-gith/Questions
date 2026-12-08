
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long totalSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;

        int ans = 0;

        for (int i = 0; i < n; i++) {

            // Left subarray sum
            prefixSum += nums[i];

            // Right subarray sum
            long suffixSum = totalSum - prefixSum;

            // Calculate averages
            long leftAvg = prefixSum / (i + 1);

            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = suffixSum / (n - i - 1);
            }

            // Calculate absolute difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Update minimum difference
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}
