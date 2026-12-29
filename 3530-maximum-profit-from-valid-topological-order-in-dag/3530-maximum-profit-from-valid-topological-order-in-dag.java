class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }

        int totalStates = 1 << n;
        int[] dp = new int[totalStates];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalStates; mask++) {
            int curr = dp[mask];
            if (curr == -1) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                int bit = 1 << v;
                if ((mask & bit) == 0 && (mask & prereq[v]) == prereq[v]) {
                    int nextMask = mask | bit;
                    int newProfit = curr + score[v] * pos;
                    if (newProfit > dp[nextMask]) {
                        dp[nextMask] = newProfit;
                    }
                }
            }
        }

        return dp[totalStates - 1];
    }
}