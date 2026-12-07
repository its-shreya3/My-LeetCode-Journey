class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Prefer placing a bucket to the right so it can also feed i + 2
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    // Bucket at i + 1 feeds hamster at i and any hamster at i + 2
                    i += 2;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    // Fallback to placing a bucket to the left
                    buckets++;
                } else {
                    // No empty spot on either side
                    return -1;
                }
            }
        }

        return buckets;
    }
}
