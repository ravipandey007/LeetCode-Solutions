class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] need = new int[n];
        for (int[] e : edges)
            need[e[1]] |= 1 << e[0];

        int full = (1 << n) - 1;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] < 0) continue;   // unreachable set

            int pos = Integer.bitCount(mask) + 1;

            // visit only the unprocessed nodes
            for (int rem = full & ~mask; rem != 0; rem &= rem - 1) {
                int i = Integer.numberOfTrailingZeros(rem);
                if ((mask & need[i]) != need[i]) continue;

                int next = mask | (1 << i);
                dp[next] = Math.max(dp[next], dp[mask] + score[i] * pos);
            }
        }
        return dp[full];
    }
}