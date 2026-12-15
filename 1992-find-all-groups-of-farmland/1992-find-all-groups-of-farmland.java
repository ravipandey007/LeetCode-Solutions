class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        ArrayList<int[]> ans = new ArrayList<>();

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                int r1 = i;
                int c1 = j;
                if(land[i][j] == 1){

                //bottom row 
                while(r1 +1 < m && land[r1 + 1][j] == 1){
                    r1++;
                }

                //right column
                while(c1 +1 < n && land[i][c1 + 1] == 1){
                    c1++;
                }

                //Storing cordinates
                ans.add(new int[]{i, j, r1, c1});
                }
                 // Mark entire rectangle visited


                 //visited 
                 for(int x = i; x <= r1; x++){
                    for(int y = j; y <= c1; y++){
                        land[x][y] = 0;
                    }
                 }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}