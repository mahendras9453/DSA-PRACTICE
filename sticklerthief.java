// gfg stickler thief
class Solution {
    public Integer[] dp;
    public int solve(int[] arr,int i){
        if(i>=arr.length) return 0;
        if(dp[i]!=null) return dp[i];
        int take=arr[i]+solve(arr,i+2);
        int skip= solve(arr,i+1);
        return dp[i]=Math.max(take,skip);
    }
    public int findMaxSum(int arr[]) {
        // code here
        dp= new Integer[arr.length];
        return solve(arr,0);
    }
}