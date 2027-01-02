class Solution {
    public int maximumPowerValue(int n) {
        if (n == 0) return 1;

        int lo = 1, hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if ((n - mid) * Math.log(mid) < (n - mid - 1) * Math.log(mid + 1))
                lo = mid + 1;
            else
                hi = mid;
        }

        long result = 1, base = lo, exp = n - lo, MOD = 1_000_000_007;
        while (exp > 0) {
            if ((exp & 1) == 1) result = result * base % MOD;
            base = base * base % MOD;
            exp >>= 1;
        }

        return (int) result;
    }
}