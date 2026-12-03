class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n == 1) return true;
        if(n == 0) return false;
        int x = n;

        while(x % 2 == 0){
            x /= 2;
        }
        if(x == 1){
            return true;
        }
        
        return false;
    }
}