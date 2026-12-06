import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        // Find starting node where outDegree - inDegree == 1, if any
        int start = pairs[0][0];
        for (int u : outDegree.keySet()) {
            int out = outDegree.getOrDefault(u, 0);
            int in = inDegree.getOrDefault(u, 0);
            if (out - in == 1) {
                start = u;
                break;
            }
        }

        List<Integer> path = new ArrayList<>();
        dfs(start, adj, path);
        Collections.reverse(path);

        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < path.size() - 1; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }
        return result;
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> adj, List<Integer> path) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.pollFirst();
            dfs(v, adj, path);
        }
        path.add(u);
    }
}
