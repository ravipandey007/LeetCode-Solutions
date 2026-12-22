class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }
        // Finding dist char
        int d = 0;
        for(int i = 0; i < 26; i++){
            if(freq[i] > 0){
                d++;
            }
        }

        if(k > d){
            return 0;
        }

        //sorting in ascending order
        Arrays.sort(freq);
        int ans = 0;
        int x = d - k;

        int count = 0; // to stop the deletation
        for(int i = 0; i < 26; i++){
            if(count == x){
                return ans;
            }
            if(freq[i] > 0){   // To avoid 0 freq array
                ans += freq[i];
                count++;
            }
        }
        return ans;
    }
}
// k no. of unique char rakhna hh.
// uska lia kitna min deletation karna hoga wo chiya.

// freq array 
// count distinct 
// int x = distinct - k  kitna char hume dlt krna hh
// sort the freq array 
// x no of element to dlt kringa..