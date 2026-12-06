import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>(); // outDegree - inDegree

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            balance.put(u, balance.getOrDefault(u, 0) + 1);
            balance.put(v, balance.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : balance.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        List<Integer> path = new ArrayList<>(pairs.length + 1);
        dfs(start, adj, path);
        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }
        return ans;
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> adj, List<Integer> path) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.removeFirst();
            dfs(v, adj, path);
        }
        path.add(u);
    }
}