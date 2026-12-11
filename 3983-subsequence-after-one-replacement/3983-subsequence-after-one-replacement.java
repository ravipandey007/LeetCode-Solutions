//constraint - 10^5 --> O(n^2) TLE
//function to dlt single - single char from t string 
// check with s.
// string builder sb.deleteCharAt O(n) give tle..
// try two pointer : 

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();

        int without = 0;
        int with = -1;

        for (int j = 0; j < t.length(); j++) {
            char c = t.charAt(j);

            int oldWithout = without;
            int oldWith = with;

            // Match without replacement
            if (oldWithout < n && s.charAt(oldWithout) == c) {
                without = oldWithout + 1;
            }

            // Match after using replacement
            if (oldWith != -1 && oldWith < n &&
                s.charAt(oldWith) == c) {
                with = oldWith + 1;
            }

            // Use replacement at current position
            if (oldWithout < n) {
                with = Math.max(with, oldWithout + 1);
            }
        }

        return without == n || with == n;
    }
}