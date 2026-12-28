class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left] += 1;
                diff[right + 1] -= 1;
            }
        }

        int currentCoverage = 0;
        boolean[] visible = new boolean[n];
        for (int i = 0; i < n; i++) {
            currentCoverage += diff[i];
            if (currentCoverage > 0) {
                visible[i] = true;
            }
        }

        int addedBulbs = 0;
        int i = 0;
        while (i < n) {
            if (!visible[i]) {
                addedBulbs++;
                i += 3;
            } else {
                i++;
            }
        }

        return addedBulbs;
    }
}