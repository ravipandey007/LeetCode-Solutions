class Solution {
    private int[] nsr(int[] arr, int n){
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for(int i = n-1; i >= 0; i--){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            result[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return result;
    }

    private int[] nsl(int[] arr, int n){
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }
            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return result;
    }

    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int[] nsl_ = nsl(arr, n);
        int[] nsr_ = nsr(arr, n);

        final int MOD = 1_000_000_007;
        long sum = 0;

        for(int i = 0; i < n; i++){
            long left = i - nsl_[i];        //choice for left side
            long right = nsr_[i] - i;       //choice for right side

            sum = (sum + arr[i] * left * right) % MOD;
        }
        return (int)sum;
    }
}