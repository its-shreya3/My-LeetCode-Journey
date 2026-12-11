class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // pref[i]: last index in t used to match s[0..i-1] (-1 if i == 0, m if impossible)
        int[] pref = new int[n + 1];
        pref[0] = -1;
        int tPtr = 0;
        for (int i = 0; i < n; i++) {
            while (tPtr < m && t.charAt(tPtr) != s.charAt(i)) {
                tPtr++;
            }
            if (tPtr < m) {
                pref[i + 1] = tPtr;
                tPtr++;
            } else {
                for (int k = i + 1; k <= n; k++) {
                    pref[k] = m;
                }
                break;
            }
        }

        // Already a subsequence with 0 replacements
        if (pref[n] < m) {
            return true;
        }

        // suff[i]: first index in t used to match s[i+1..n-1] (m if i == n-1, -1 if impossible)
        int[] suff = new int[n];
        suff[n - 1] = m;
        int rPtr = m - 1;
        for (int i = n - 2; i >= 0; i--) {
            char need = s.charAt(i + 1);
            while (rPtr >= 0 && t.charAt(rPtr) != need) {
                rPtr--;
            }
            if (rPtr >= 0) {
                suff[i] = rPtr;
                rPtr--;
            } else {
                for (int k = i; k >= 0; k--) {
                    suff[k] = -1;
                }
                break;
            }
        }

        // Try replacing character at index i
        for (int i = 0; i < n; i++) {
            int leftEnd = pref[i];
            int rightStart = suff[i];
            if (leftEnd != m && rightStart != -1 && leftEnd + 1 < rightStart) {
                return true;
            }
        }

        return false;
    }
}
