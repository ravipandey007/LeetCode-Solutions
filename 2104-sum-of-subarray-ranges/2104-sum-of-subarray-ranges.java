class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;
        for(int i = 0; i < n; i++){
            long mx = Long.MIN_VALUE;
            long mn = Long.MAX_VALUE;
            for(int j = i; j < n; j++){
                mx = Math.max(mx, nums[j]);
                mn = Math.min(mn, nums[j]);

                ans += mx - mn;
            }
        }
        return ans;
    }
}