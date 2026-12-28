
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark existing bulb coverage using difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int ans = 0;
        int cover = 0;
        int i = 0;

        while (i < n) {
            cover += diff[i];

            if (cover > 0) {
                i++;
                continue;
            }

            // Place additional bulb as far right as possible
            int pos = Math.min(n - 1, i + 1);

            ans++;

            // Its coverage is [pos-1, pos+1]
            int l = Math.max(0, pos - 1);
            int r = Math.min(n - 1, pos + 1);

            diff[l]++;
            diff[r + 1]--;

            cover++;

            i++;
        }

        return ans;
    }
}
