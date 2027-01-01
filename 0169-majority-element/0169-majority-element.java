class Solution {
    public int majorityElement(int[] nums) {
       int candi = 0;
       int count = 0;

       for(int x : nums){
        if(count == 0){
            candi = x;
        }
        count += (x == candi) ? 1 : -1;
       }
       return candi;
    }
}