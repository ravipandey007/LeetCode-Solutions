class Solution {
    private int n;
    private int[] score, need, order, memo;

    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        this.score = score;

        need = new int[n];
        for (int[] e : edges)
            need[e[1]] |= 1 << e[0];

        // node indices sorted by score, ascending
        order = IntStream.range(0, n)
                .boxed()
                .sorted((a, b) -> score[a] - score[b])
                .mapToInt(Integer::intValue)
                .toArray();

        memo = new int[1 << n];
        Arrays.fill(memo, -1);
        return dfs(0);
    }

    private int dfs(int mask) {
        if (mask == (1 << n) - 1) return 0;
        if (memo[mask] != -1) return memo[mask];

        int pos = Integer.bitCount(mask) + 1;
        int best = 0;
        boolean smallerBlocked = false;

        for (int i : order) {
            if ((mask & (1 << i)) != 0) continue;

            if ((mask & need[i]) != need[i]) {
                smallerBlocked = true;
                continue;
            }

            best = Math.max(best, score[i] * pos + dfs(mask | (1 << i)));
            if (!smallerBlocked) break;   // global minimum is free: take it
        }
        return memo[mask] = best;
    }
}