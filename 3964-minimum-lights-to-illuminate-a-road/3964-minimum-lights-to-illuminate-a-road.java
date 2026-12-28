class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Record illumination ranges in O(n) using a difference array
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Build prefix sum to determine visibility at each index
        int[] covered = new int[n];
        int running = 0;
        for (int i = 0; i < n; i++) {
            running += diff[i];
            covered[i] = running;
        }

        // Step 3: Greedily place additional bulbs
        int addedBulbs = 0;
        int i = 0;
        while (i < n) {
            if (covered[i] == 0) {
                // Place bulb at i + 1 (or i if i == n - 1, which still ends the loop)
                // Covers positions i, i + 1, and i + 2
                addedBulbs++;
                i += 3;
            } else {
                i++;
            }
        }

        return addedBulbs;
    }
}