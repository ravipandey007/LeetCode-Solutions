class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int i = n - 2;

        // Step 1: find the breaking point
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;

        // Step 2: swap with the next greater element
        if (i >= 0) {
            int j = n - 1;
            while (nums[j] <= nums[i]) j--;
            swap(nums, i, j);
        }

        // Step 3: reverse the suffix
        for (int l = i + 1, r = n - 1; l < r; l++, r--) {
            swap(nums, l, r);
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
