class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // Check if s is already a subsequence of t (at most one replacement => zero is allowed)
        int p = 0;
        for (int q = 0; q < m && p < n; q++) {
            if (s.charAt(p) == t.charAt(q)) {
                p++;
            }
        }
        if (p == n) {
            return true;
        }

        // pref[i]: earliest index in t matching s[0..i] in order, or -1 if impossible
        int[] pref = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pref[i] = j;
                j++;
            } else {
                pref[i] = -1;
            }
        }

        // suf[i]: latest index in t matching s[i..n-1] in order, or -1 if impossible
        int[] suf = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suf[i] = j;
                j--;
            } else {
                suf[i] = -1;
            }
        }

        // Try replacing character at index i with any character
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            if (i > 0 && left == -1) {
                continue;
            }

            int right = (i == n - 1) ? m : suf[i + 1];
            if (i < n - 1 && right == -1) {
                continue;
            }

            // Need at least one index strictly between left and right in t
            if (right - left >= 2) {
                return true;
            }
        }

        return false;
    }
}