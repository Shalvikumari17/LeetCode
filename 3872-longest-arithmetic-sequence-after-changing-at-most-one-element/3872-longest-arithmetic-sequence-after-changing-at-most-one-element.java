class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // leftRun[i]: length of longest unmodified arithmetic subarray ending at i
        // leftSameDiff[i]: length of run ending at i with step (nums[i] - nums[i-1])
        int[] leftRun = new int[n];
        int[] leftSameDiff = new int[n];
        leftRun[0] = 1;
        leftSameDiff[0] = 1;

        for (int i = 1; i < n; i++) {
            int diff = nums[i] - nums[i - 1];
            if (i >= 2 && nums[i - 1] - nums[i - 2] == diff) {
                leftRun[i] = leftRun[i - 1] + 1;
                leftSameDiff[i] = leftSameDiff[i - 1] + 1;
            } else {
                leftRun[i] = 2;
                leftSameDiff[i] = 2;
            }
        }

        // rightRun[i]: length of longest unmodified arithmetic subarray starting at i
        // rightSameDiff[i]: length of run starting at i with step (nums[i+1] - nums[i])
        int[] rightRun = new int[n];
        int[] rightSameDiff = new int[n];
        rightRun[n - 1] = 1;
        rightSameDiff[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            int diff = nums[i + 1] - nums[i];
            if (i + 2 < n && nums[i + 2] - nums[i + 1] == diff) {
                rightRun[i] = rightRun[i + 1] + 1;
                rightSameDiff[i] = rightSameDiff[i + 1] + 1;
            } else {
                rightRun[i] = 2;
                rightSameDiff[i] = 2;
            }
        }

        int ans = Math.min(n, 3);
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.min(n, leftRun[i] + 1));
            ans = Math.max(ans, Math.min(n, rightRun[i] + 1));
        }

        // Bridge across index i by replacing nums[i]
        for (int i = 1; i < n - 1; i++) {
            long span = (long) nums[i + 1] - (long) nums[i - 1];
            if (span % 2 == 0) {
                long d = span / 2;
                int leftLen = 1;
                if (i >= 2 && (long) nums[i - 1] - (long) nums[i - 2] == d) {
                    leftLen = leftSameDiff[i - 1];
                }

                int rightLen = 1;
                if (i + 2 < n && (long) nums[i + 2] - (long) nums[i + 1] == d) {
                    rightLen = rightSameDiff[i + 1];
                }

                ans = Math.max(ans, leftLen + 1 + rightLen);
            }
        }

        return ans;
    }
}