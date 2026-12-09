class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        boolean[][] canMap = new boolean[128][128];
        for (char[] pair : mappings) {
            canMap[pair[0]][pair[1]] = true;
        }

        for (int start = 0; start <= n - m; start++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char targetInS = s.charAt(start + j);
                char currentInSub = sub.charAt(j);
                if (targetInS != currentInSub && !canMap[currentInSub][targetInS]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}
