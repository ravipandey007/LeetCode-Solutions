class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> mp = new HashMap<>();  // number -> idx 

        //store no and its idx
        for(int i = 0; i < nums.length; i++){
            mp.put(nums[i], i);
        }

        //Perform operations
        for(int [] vec : operations){
            int num = vec[0];
            int idx = mp.get(num);

            nums[idx] = vec[1];

            mp.put(vec[1], idx);
        }

        return nums;
    }
}