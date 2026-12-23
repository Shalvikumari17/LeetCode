class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        for (int i = 0; i < 26; i++) {
            lastPos[i] = -1;
        }

        long total = 0;
        long currentAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            currentAppeal += i - lastPos[idx];
            total += currentAppeal;
            lastPos[idx] = i;
        }

        return total;
    }
}