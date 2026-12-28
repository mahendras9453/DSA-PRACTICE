// leetcode 1092 Shortest common supersequence
class Solution {
    public static Integer[][] dp;
    public static int solve(String s1, String s2, int i, int j){
        if(i==s1.length()) return s2.length()-j;
         if(j==s2.length()) return s1.length()-i;
         if(dp[i][j]!=null) return dp[i][j];
         if(s1.charAt(i)==s2.charAt(j)) return  dp[i][j]=1+ solve(s1,s2,i+1,j+1);
         int a= 1+ solve(s1,s2,i+1,j);
        int b=1+solve(s1,s2,i,j+1);
         return dp[i][j]=Math.min(a,b);

    }
    public String shortestCommonSupersequence(String s1, String s2) {
        dp=new Integer[s1.length()][s2.length()];
        StringBuilder ans = new StringBuilder();

        int i=0, j=0;

        while(i<s1.length() && j<s2.length()) {
            if(s1.charAt(i)==s2.charAt(j)) {
                ans.append(s1.charAt(i));
                i++;
                j++;
            }
            else if(solve(s1,s2,i+1,j)<=solve(s1,s2,i,j+1)) {
                ans.append(s1.charAt(i));
                i++;
            }
            else {
                ans.append(s2.charAt(j));
                j++;
            }
        }

        ans.append(s1.substring(i));
        ans.append(s2.substring(j));

        return ans.toString();
    }
}