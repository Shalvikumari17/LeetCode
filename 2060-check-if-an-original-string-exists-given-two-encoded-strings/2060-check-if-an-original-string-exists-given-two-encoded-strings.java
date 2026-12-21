import java.util.HashSet;
import java.util.Set;

class Solution {
    private String s1, s2;
    private int n1, n2;
    private Set<Long> visited;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        this.visited = new HashSet<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        // Pack (i, j, diff + 1000) into a single long key for memoization
        long key = (((long) i) << 24) | (((long) j) << 16) | (long) (diff + 1000);
        if (visited.contains(key)) {
            return false;
        }

        // 1. Expand digit run in s1
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n1 && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    return true;
                }
            }
        }
        // 2. Expand digit run in s2
        else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n2 && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    return true;
                }
            }
        }
        // 3. s1 has extra wildcard length -> consume a char from s2
        else if (diff > 0) {
            if (j < n2 && dfs(i, j + 1, diff - 1)) {
                return true;
            }
        }
        // 4. s2 has extra wildcard length -> consume a char from s1
        else if (diff < 0) {
            if (i < n1 && dfs(i + 1, j, diff + 1)) {
                return true;
            }
        }
        // 5. Aligned at two letters
        else {
            if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                if (dfs(i + 1, j + 1, 0)) {
                    return true;
                }
            }
        }

        visited.add(key);
        return false;
    }
}