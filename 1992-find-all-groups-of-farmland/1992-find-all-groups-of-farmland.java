class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        ArrayList<int[]> ans = new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                    if((i>0 && land[i-1][j]==1) || (j>0 && land[i][j-1]==1)) continue;
                    int x = i;
                    int y = j;
                    while(x<m-1 && land[x+1][y]==1) x++;
                    while(y<n-1 && land[x][y+1]==1) y++;
                    ans.add(new int[]{i,j,x,y});
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}