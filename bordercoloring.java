// leetcode 1034 border coloring
class Solution {
    int oc;
     List<int[]> borders = new ArrayList<>();

    public void dfs(int[][] grid, int i, int j ){
    if(i<0 || i>=grid.length || j<0 || j>=grid[0].length) return;
    if(grid[i][j]!=oc) return;
    grid[i][j]=-oc;
    dfs(grid,i+1,j);
     dfs(grid,i,j+1);
      dfs(grid,i-1,j);
       dfs(grid,i,j-1);

    }

    public int[][] colorBorder(int[][] grid, int row, int col, int color) {
         oc= grid[row][col];
         dfs(grid,row,col);
          int[][] dir ={{1,0},{-1,0},{0,1},{0,-1}};
         for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==-oc){
                   boolean border= false;
                   if(i==0 || j ==0 || i==grid.length-1 || j==grid[0].length-1) border=true;
                  else{
                    for(int[]  d : dir){
                    int nr= i+d[0];
                    int nc=j+d[1];
                   if(Math.abs(grid[nr][nc]) != oc) {
                                border= true;
                                break;
                            }
                   }
                  }
                 if (border)
                        borders.add(new int[]{i, j});
                  else grid[i][j]=oc;
                }
            }
         }
          for (int[] cell : borders) {
            grid[cell[0]][cell[1]] = color;
        }
         return grid;
    }
}