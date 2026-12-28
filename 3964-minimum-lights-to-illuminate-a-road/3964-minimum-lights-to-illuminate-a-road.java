class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark ranges covered by existing working bulbs using a difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Greedily place additional bulbs where needed
        int added = 0;
        int active = 0;
        int[] lit = new int[n];

        for (int i = 0; i < n; i++) {
            active += diff[i];
            lit[i] = active;
        }

        int i = 0;
        while (i < n) {
            if (lit[i] == 0) {
                // Place a bulb at i + 1 (or n - 1), covering i, i + 1, and i + 2
                added++;
                i += 3;
            } else {
                i++;
            }
        }

        return added;
    }
}