class Solution {
    public int secondHighest(String s) {
        int highest = -1;
        int secondHighest = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 'a' && ch <= 'z') continue;

            int digit = ch - '0';
            if (digit > highest) {
                secondHighest = highest;
                highest = digit;
            } else if (digit < highest && digit > secondHighest) {
                secondHighest = digit;
            }
        }
        return secondHighest;
    }
}