class Solution {
    long[] prefx;
    long[] costprefx;

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        prefx = new long[n];
        costprefx = new long[n];

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            prefx[i] = sum;
        }

        sum = 0;
        for (int i = 0; i < n; i++) {
            sum += cost[i];
            costprefx[i] = sum;
        }

        // dp[i] = min cost to partition nums[i ... n-1]
        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            long prevCost = (i == 0) ? 0 : costprefx[i - 1];
            long suffixCost = costprefx[n - 1] - prevCost;
            long kPenalty = (long) k * suffixCost;

            for (int j = i; j < n; j++) {
                long subCost = costprefx[j] - prevCost;
                long current = prefx[j] * subCost + kPenalty + dp[j + 1];
                if (current < best) {
                    best = current;
                }
            }
            dp[i] = best;
        }

        return dp[0];
    }
}
