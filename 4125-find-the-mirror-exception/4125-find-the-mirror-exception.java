class Solution {
    public static int rev(int num){
        int rev = 0;
        while(num > 0){
            int digit = num % 10;
            rev = rev * 10 + digit;
            num /= 10;
        }
        return rev;
    }

    public static boolean findNum(int[] nums, int num){
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == num){
                return true;
            }
        }
        return false;
    }
    
    public int findMirrorException(int[] nums) {
        int n = nums.length; 
        for(int i = 0; i < n; i++){
            if(!findNum(nums, rev(nums[i]))){
                return nums[i];
            }
        }
        return -1;
    }
}