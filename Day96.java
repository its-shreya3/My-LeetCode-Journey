
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Mark coverage of existing bulbs using difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int count = 0;
        int active = 0;
        int i = 0;

        while (i < n) {
            active += diff[i];

            if (active > 0) {
                // Current position is already illuminated
                i++;
            } else {
                // Install an additional bulb as far right
                // as possible while covering position i.
                int pos = Math.min(i + 1, n - 1);

                count++;

                // New bulb covers [pos - 1, pos + 1]
                // Skip positions covered by this bulb.
                i = pos + 2;

                // Existing coverage is still represented
                // by the difference array.
            }
        }

        return count;
    }
}
