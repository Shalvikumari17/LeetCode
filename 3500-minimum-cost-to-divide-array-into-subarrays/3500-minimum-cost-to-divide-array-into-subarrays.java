import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[0] = 0;

        for (int j = 1; j <= n; j++) {
            long best = Long.MAX_VALUE / 4;
            for (int i = 0; i < j; i++) {
                long suffixCost = totalCost - prefCost[i];
                long subCost = prefNums[j] * (prefCost[j] - prefCost[i]) + k * suffixCost;
                best = Math.min(best, dp[i] + subCost);
            }
            dp[j] = best;
        }

        return dp[n];
    }
}