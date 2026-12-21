class Solution {
    private static final int OFFSET = 1000;
    private Boolean[][][] memo;
    private String s1, s2;
    private int n, m;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        this.memo = new Boolean[n + 1][m + 1][OFFSET * 2 + 1];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }
        if (Math.abs(diff) > OFFSET) {
            return false;
        }

        Boolean cached = memo[i][j][diff + OFFSET];
        if (cached != null) {
            return cached;
        }

        boolean ans = false;

        if (diff > 0) {
            if (i < n) {
                if (Character.isDigit(s1.charAt(i))) {
                    ans = expandDigits(s1, i, (nextIdx, val) -> dfs(nextIdx, j, diff - val));
                } else {
                    ans = dfs(i + 1, j, diff - 1);
                }
            }
        } else if (diff < 0) {
            if (j < m) {
                if (Character.isDigit(s2.charAt(j))) {
                    ans = expandDigits(s2, j, (nextIdx, val) -> dfs(i, nextIdx, diff + val));
                } else {
                    ans = dfs(i, j + 1, diff + 1);
                }
            }
        } else { // diff == 0
            if (i < n && j < m) {
                char c1 = s1.charAt(i);
                char c2 = s2.charAt(j);
                if (!Character.isDigit(c1) && !Character.isDigit(c2)) {
                    ans = (c1 == c2) && dfs(i + 1, j + 1, 0);
                } else {
                    if (Character.isDigit(c1)) {
                        ans |= expandDigits(s1, i, (nextIdx, val) -> dfs(nextIdx, j, -val));
                    }
                    if (!ans && Character.isDigit(c2)) {
                        ans |= expandDigits(s2, j, (nextIdx, val) -> dfs(i, nextIdx, val));
                    }
                }
            }
        }

        memo[i][j][diff + OFFSET] = ans;
        return ans;
    }

    @FunctionalInterface
    private interface DigitTransition {
        boolean apply(int nextIdx, int val);
    }

    private boolean expandDigits(String s, int start, DigitTransition transition) {
        int val = 0;
        for (int k = start; k < s.length() && Character.isDigit(s.charAt(k)); k++) {
            val = val * 10 + (s.charAt(k) - '0');
            if (transition.apply(k + 1, val)) {
                return true;
            }
        }
        return false;
    }
}
