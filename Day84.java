class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] pref = new int[n];
        int[] suff = new int[n];

        pref[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 1;
            }
            ans = Math.max(ans, pref[i]);
        }

        suff[n - 1] = 1;
        ans = Math.max(ans, suff[n - 1]);
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            } else {
                suff[i] = 1;
            }
            ans = Math.max(ans, suff[i]);
        }

        for (int i = 0; i < n; i++) {
            int left = (i > 0) ? pref[i - 1] : 0;
            int right = (i + 1 < n) ? suff[i + 1] : 0;

            // Extend either side by 1 using nums[i] as the replaced element
            ans = Math.max(ans, left + 1);
            ans = Math.max(ans, right + 1);

            // Connect left and right runs if nums[i] can bridge them
            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left + 1 + right);
            }
        }

        return ans;
    }
}
