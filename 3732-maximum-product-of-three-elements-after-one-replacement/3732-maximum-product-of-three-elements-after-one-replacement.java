class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int m1 = Integer.MIN_VALUE;
        int m2 = Integer.MIN_VALUE;
        
        for(int i = 0; i < n; i++){
            int abs = Math.abs(nums[i]);

            if(abs > m1){
                m2 = m1;
                m1 = abs;
            }else if(abs > m2){
                m2 = abs;
            }
        }

        return 1L * m1 * m2  * 100000L;
    }
}
// find largest ans 2nd largest element.
// to loops can cause error is same element exist.