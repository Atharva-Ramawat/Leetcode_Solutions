
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Calculate coverage of existing bulbs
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
        int addedRight = -1;

        // Step 2: Find uncovered positions
        for (int i = 0; i < n; i++) {
            active += diff[i];

            // Already covered by an additional bulb
            if (i <= addedRight) {
                continue;
            }

            // Not covered by any existing bulb
            if (active == 0) {
                count++;

                // Install a bulb at i + 1
                addedRight = Math.min(n - 1, i + 2);
            }
        }

        return count;
    }
}
