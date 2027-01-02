class Solution {
    public int secondHighest(String text) {
       int largest = -1;
        int runnerUp = -1;

        for (int i = 0; i < text.length(); i++) {
            char symbol = text.charAt(i);
            if (symbol >= 'a' && symbol <= 'z') continue;

            int value = symbol - '0';
            if (value > largest) {
                runnerUp = largest;
                largest = value;
            } else if (value < largest && value > runnerUp) {
                runnerUp = value;
            }
        }
        return runnerUp;
    }
}