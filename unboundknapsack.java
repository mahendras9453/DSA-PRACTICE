// gfg unbound knapsack
class Solution {
    static Integer[][] dp;
    public int solve(int[] val, int wt[],int c, int i){
        if(c==0) return 0;
        if(i>=val.length) return 0;
        int take=0;
        if(dp[c][i]!=null) return dp[c][i];
       if(c>=wt[i]){
         take=val[i]+solve(val,wt,c-wt[i],i);
       }
         int nt=solve(val,wt,c,i+1);
        return dp[c][i]= Math.max(nt,take);
        
        
    }
    public int knapSack(int val[], int wt[], int c) {
        // code here
        dp= new Integer[c+1][val.length];
        return solve(val,wt,c,0);
    }
}