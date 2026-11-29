class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int k = 0; k < requests.length; k++) {
            int u = requests[k][0];
            int v = requests[k][1];

            int ru = find(parent, u);
            int rv = find(parent, v);

            if (ru == rv) {
                result[k] = true;
                continue;
            }

            boolean possible = true;

            for (int[] r : restrictions) {
                int a = find(parent, r[0]);
                int b = find(parent, r[1]);

                if ((a == ru && b == rv) || (a == rv && b == ru)) {
                    possible = false;
                    break;
                }
            }

            result[k] = possible;

            if (possible) {
                parent[rv] = ru;
            }
        }

        return result;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}
