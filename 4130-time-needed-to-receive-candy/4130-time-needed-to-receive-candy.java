class Solution {
    public int candyDistribution(int a, int c) {
       int time = 0; 

       int children = c + 1;

       while(children > 0){
        int cC = Math.min(children, 8);
        int aC = Math.min(a, 4);

        int remaining = 12 - cC - aC;

        //Destribution unused candies
        if(children > cC){
            int extra = Math.min(remaining, children - cC);
            cC += extra;
        }else{
            int extra = Math.min(remaining, a - aC);
            aC += extra;
        }

        children -= cC;
        a -= aC;

        time += 5;

        
       }
       return time - 5;
    }
}