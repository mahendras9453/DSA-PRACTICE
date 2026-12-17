// leetcode 1314 matrix block sum 
class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {
        int m= mat.length;
        int n=mat[0].length;
        int [][] ps= new int[m+1][n+1];
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                ps[i][j]=mat[i-1][j-1]
                        + ps[i-1][j]+ ps[i][j-1] -ps[i-1][j-1];
            }
        }
         int [][] ans= new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int r1=Math.max(0,i-k);
                int c1=Math.max(0,j-k);
                int r2=Math.max(m-1,i+k);
                 int c2=Math.max(n-1,j+k);
                 ans[i][j]=ps[r2+1][c2+1] -ps[r1][c2+1]-ps[r2+1][c1]+ps[r1][c1];
            }
        }
        return ans;

    }
}