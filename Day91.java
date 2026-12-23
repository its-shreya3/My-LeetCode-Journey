class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long total = 0;
        long currentEndingSum = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            currentEndingSum += i - last[c];
            total += currentEndingSum;
            last[c] = i;
        }

        return total;
    }
}
