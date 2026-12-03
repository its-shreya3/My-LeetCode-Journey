import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        int[] itemInDegree = new int[n];

        List<Set<Integer>> groupGraph = new ArrayList<>(groupCount);
        for (int i = 0; i < groupCount; i++) {
            groupGraph.add(new HashSet<>());
        }
        int[] groupInDegree = new int[groupCount];

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                int prevGroup = group[prev];
                if (prevGroup != currGroup && groupGraph.get(prevGroup).add(currGroup)) {
                    groupInDegree[currGroup]++;
                }
            }
        }

        List<Integer> orderedGroups = topoSort(groupGraph, groupInDegree, groupCount);
        if (orderedGroups.size() != groupCount) {
            return new int[0];
        }

        List<Integer> orderedItems = topoSortList(itemGraph, itemInDegree, n);
        if (orderedItems.size() != n) {
            return new int[0];
        }

        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : orderedItems) {
            groupedItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : orderedGroups) {
            List<Integer> itemsInGroup = groupedItems.get(g);
            if (itemsInGroup != null) {
                for (int item : itemsInGroup) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<Set<Integer>> graph, int[] inDegree, int count) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(count);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }

    private List<Integer> topoSortList(List<List<Integer>> graph, int[] inDegree, int count) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(count);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}
