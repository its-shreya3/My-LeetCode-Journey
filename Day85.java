
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int m = n - 1;

        long[] diff = new long[m];
        int[] left = new int[m];
        int[] right = new int[m];

        for (int i = 0; i < m; i++) {
            diff[i] = (long) nums[i + 1] - nums[i];
        }

        left[0] = 1;

        for (int i = 1; i < m; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        right[m - 1] = 1;

        for (int i = m - 2; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int ans = 2;

        for (int i = 0; i < m; i++) {
            ans = Math.max(ans, left[i] + 2);
        }

        for (int i = 0; i < m - 1; i++) {
            long sum = (long) nums[i + 2] - nums[i];

            if (sum % 2 != 0) {
                continue;
            }

            long d = sum / 2;

            int l = 0;
            int r = 0;

            if (i > 0 && diff[i - 1] == d) {
                l = left[i - 1];
            }

            if (i + 2 < m && diff[i + 2] == d) {
                r = right[i + 2];
            }

            ans = Math.max(ans, l + r + 3);
        }

        return Math.min(ans, n);
    }
}
