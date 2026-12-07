class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // 1. Greedily try placing a bucket to the right
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    // Skip i + 1 (the bucket) and i + 2 (already fed if it's a hamster)
                    i += 2;
                } 
                // 2. Otherwise, fall back to placing a bucket to the left
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // 3. Trapped hamster with no adjacent empty space
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}