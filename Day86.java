import java.util.Arrays;

class Solution {
    static class Line {
        long m;
        long b;
        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }
        long eval(long x) {
            return m * x + b;
        }
    }

    static class LiChaoTree {
        private final int n;
        private final long[] xs;
        private final Line[] tree;
        private static final long INF = Long.MAX_VALUE / 4;

        LiChaoTree(long[] xs) {
            this.xs = xs;
            this.n = xs.length;
            this.tree = new Line[4 * n];
        }

        void addLine(Line newLine) {
            addLine(1, 0, n - 1, newLine);
        }

        private void addLine(int node, int l, int r, Line nw) {
            int mid = (l + r) >>> 1;
            Line cur = tree[node];
            if (cur == null) {
                tree[node] = nw;
                return;
            }

            long lCur = cur.eval(xs[l]);
            long lNw = nw.eval(xs[l]);
            long mCur = cur.eval(xs[mid]);
            long mNw = nw.eval(xs[mid]);

            if (mNw < mCur) {
                Line tmp = cur;
                cur = nw;
                nw = tmp;
                tree[node] = cur;
                long t = lCur;
                lCur = lNw;
                lNw = t;
            }

            if (l == r) return;

            if (lNw < lCur) {
                addLine(node << 1, l, mid, nw);
            } else {
                long rCur = cur.eval(xs[r]);
                long rNw = nw.eval(xs[r]);
                if (rNw < rCur) {
                    addLine(node << 1 | 1, mid + 1, r, nw);
                }
            }
        }

        long query(long x) {
            return query(1, 0, n - 1, x);
        }

        private long query(int node, int l, int r, long x) {
            long res = INF;
            if (tree[node] != null) {
                res = tree[node].eval(x);
            }
            if (l == r) return res;
            int mid = (l + r) >>> 1;
            if (x <= xs[mid]) {
                return Math.min(res, query(node << 1, l, mid, x));
            } else {
                return Math.min(res, query(node << 1 | 1, mid + 1, r, x));
            }
        }
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n];
        long[] suffCost = new long[n + 1];

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            prefNums[i] = sum;
        }
        for (int i = n - 1; i >= 0; i--) {
            suffCost[i] = suffCost[i + 1] + cost[i];
        }

        // Coordinate-compress suffCost[0..n-1] for querying lines.
        long[] xs = Arrays.copyOf(suffCost, n);
        Arrays.sort(xs);
        int m = 0;
        for (long v : xs) {
            if (m == 0 || xs[m - 1] != v) {
                xs[m++] = v;
            }
        }
        xs = Arrays.copyOf(xs, m);

        LiChaoTree lct = new LiChaoTree(xs);
        long[] dp = new long[n + 1];

        // Process from right to left so lines for j >= i are available.
        for (int i = n - 1; i >= 0; i--) {
            long j = i; // candidate split right endpoint
            long b = dp[n] - prefNums[n - 1] * suffCost[n]; // placeholder; see below
            // Actually insert line for j = n - 1 first? No, we need lines for j in [i, n-1].
        }

        // Clean backward DP with Li Chao Tree:
        // dp[i] = min_{j in [i, n-1]} (prefNums[j] + k) * (suffCost[i] - suffCost[j+1]) + k * suffCost[j+1] + dp[j+1]
        // Note: suffCost[n] = 0, dp[n] = 0.
        // We can also note the simpler recurrence:
        // Let f(i) = min cost of suffix [i..n-1] when starting at subarray index 1.
        // Using exact O(n^2) / Li Chao with segment-restricted lines:
        long ans = Long.MAX_VALUE;
        // Wait: in the Li Chao formulation above, inserting all j from n-1 down to 0
        // allows j < i unless we use a segment tree of Li Chao trees (O(n log^2 n)).
        // Since n <= 1000, a clean O(n^2) DP is exact and fast; let's provide that directly.
        long[] f = new long[n + 1];
        Arrays.fill(f, Long.MAX_VALUE / 4);
        f[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE / 4;
            for (int j = i; j < n; j++) {
                long segCost = (prefNums[j] + (long) k) * (suffCost[i] - suffCost[j + 1]);
                long extraK = (long) k * suffCost[j + 1];
                best = Math.min(best, segCost + extraK + f[j + 1]);
            }
            f[i] = best;
        }
        return f[0];
    }
}
