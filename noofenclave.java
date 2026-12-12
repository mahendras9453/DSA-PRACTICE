// leetcode 120 no of enclove
class Solution {
    int m;
    int n;
    int count=0;
    public void dfs(int[][] grid ,int i,int j){
        if(i<0 || i>=m || j<0 || j>=n || grid[i][j]==0) return;
        grid[i][j]=0;
        count--;
        dfs(grid,i+1,j);
        dfs(grid,i,j+1);
        dfs(grid,i-1,j);
        dfs(grid,i,j-1);

    }
    public int numEnclaves(int[][] grid) {
        m= grid.length;
        n= grid[0].length;
       
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1) count++;
            }
        }
     for(int i=0;i<m;i++){
        if(grid[i][0]==1) dfs(grid,i,0);
     }
     for(int j=0;j<n;j++){
        if(grid[0][j]==1) dfs(grid,0,j);
     }
     for(int i=0;i<m;i++){
        if(grid[i][n-1]==1) dfs(grid,i,n-1);
     }
     for(int j=0;j<n;j++){
        if(grid[m-1][j]==1) dfs(grid,m-1,j);
     }
     return count;
        
    }
}