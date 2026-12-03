import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Give every ungrouped item (-1) its own unique group ID
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }
        int totalGroups = nextGroupId;

        // 2. Build item graph and group graph
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<Set<Integer>> groupGraph = new ArrayList<>(totalGroups);
        int[] groupIndegree = new int[totalGroups];
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                // Item dependency: prev -> curr
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                // Group dependency if in different groups: group[prev] -> group[curr]
                int gPrev = group[prev];
                int gCurr = group[curr];
                if (gPrev != gCurr && groupGraph.get(gPrev).add(gCurr)) {
                    groupIndegree[gCurr]++;
                }
            }
        }

        // 3. Topological sort on items and on groups
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        if (itemOrder.size() < n) {
            return new int[0];
        }

        List<List<Set<Integer>>> unused = null; // keep structure clean
        List<List<Integer>> groupAdj = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            groupAdj.add(new ArrayList<>(groupGraph.get(g)));
        }
        List<Integer> groupOrder = topoSort(groupAdj, groupIndegree, totalGroups);
        if (groupOrder.size() < totalGroups) {
            return new int[0];
        }

        // 4. Bucket sorted items by group, then emit in groupOrder
        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : itemOrder) {
            groupedItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> itemsInGroup = groupedItems.get(g);
            if (itemsInGroup != null) {
                for (int item : itemsInGroup) {
                    result[idx++] = item;
                }
            }
        }
        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> adj, int[] indegree, int count) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(count);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : adj.get(node)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}