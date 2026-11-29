class Solution {
    public int countValidStrings(int n, int k) {
        int MOD = 1000000007;
        long ans = 1;
        for(int i = 0; i < n; i ++){
            int choice;
            if(i < k){
                choice = 26;
            }
            else{
                choice = 25;
            }
            ans = (ans * choice) % MOD;
        }
        return (int)ans;
    }
}