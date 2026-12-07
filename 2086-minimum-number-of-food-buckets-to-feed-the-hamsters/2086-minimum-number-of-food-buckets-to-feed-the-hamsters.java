class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();

        int count = 0; 
        int i = 0; 

        while(i < n){
            if(hamsters.charAt(i) == 'H'){
                if(i + 1 < n && hamsters.charAt(i + 1) == '.'){
                    // Place food to the right of this hamster; it also covers the hamster at i + 2
                    count++;
                    i += 3;
                }else if(i - 1 >= 0 && hamsters.charAt(i-1) == '.'){
                    // Can't place on the right, so place on th left
                    count++;
                    i++;
                }else{
                    // Hamster has no free adj spot
                    return -1;
                }
        }else{
            i++;
        }
    }
        return count;
    }
}