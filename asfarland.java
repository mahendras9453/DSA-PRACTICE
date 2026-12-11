// leetcode 1162 As far from the land possible
class Solution {
    public int maxDistance(int[][] grid) {
         int count=0;
        int row=grid.length;
        int col=grid[0].length;
       
        int[][] dirs={{-1,0},{0,1},{1,0},{0,-1}};
        Queue<int[]> q= new LinkedList<>();
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]==1){
                    q.offer(new int[]{i,j});
                }
            }
        }
        if(q.size()==0 || q.size()==row*col) return -1;
        while(!q.isEmpty()){
            int qsize=q.size();
          
            for(int i=0;i<qsize;i++){
                int[] arr=q.poll();
                for(int[] d : dirs){
                   int nrow= arr[0] + d[0];
                     int ncol= arr[1] + d[1];
                     if(nrow>=0 && ncol>=0 && nrow<row && ncol<col && grid[nrow][ncol]==0){
                        
                          q.offer(new int[]{nrow,ncol});
                       grid[nrow][ncol]=1;
                     }
                }
               
                
            }
            count++;
        }
        return count-1;

    }
}