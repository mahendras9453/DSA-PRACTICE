// leetcode 279 Perfect square
class Solution {
    public Integer[][] dp;
    public int solve(List<Integer> list , int sum , int i){
        if(sum==0) return 0;
        if(i>=list.size()) return Integer.MAX_VALUE ;
        int take=Integer.MAX_VALUE;
        if(dp[i][sum]!=null) return dp[i][sum];
        if(sum>=list.get(i)){
            take=solve(list,sum-list.get(i),i);
            if(take!=Integer.MAX_VALUE) take=take+1;
        }
        int nt=solve(list,sum,i+1);
        return dp[i][sum]=Math.min(take,nt);
    }
    public int numSquares(int n) {
        List<Integer> list= new ArrayList<>();
        for(int i=1;i*i<=n;i++){
            list.add(i*i);
        }
        dp=new Integer[list.size()][n+1];
    return solve(list,n,0);
    }
}