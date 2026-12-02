import java.util.*;

class Solution {
    static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return;
            }
            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        UnionFind uf = new UnionFind(n);

        for (List<Integer> pair : pairs) {
            uf.union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Integer>> indicesByRoot = new HashMap<>();
        Map<Integer, List<Character>> charsByRoot = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = uf.find(i);
            indicesByRoot.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
            charsByRoot.computeIfAbsent(root, k -> new ArrayList<>()).add(s.charAt(i));
        }

        char[] result = new char[n];
        for (Map.Entry<Integer, List<Integer>> entry : indicesByRoot.entrySet()) {
            int root = entry.getKey();
            List<Integer> indices = entry.getValue();
            List<Character> chars = charsByRoot.get(root);

            Collections.sort(chars);
            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

        return new String(result);
    }
}