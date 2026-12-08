// leetcode setmis match
class Solution {
    public int[] findErrorNums(int[] nums) {
        int n= nums.length;
      boolean[] arr= new boolean[n+1];
      int[] ans=new int[2];
      for(int num : nums){
         if(arr[num]==true)  ans[0]=num;
         else arr[num]=true;
      }
      for(int i=1;i<n+1;i++){
        if(arr[i]==false) ans[1]=i;
      }
      return ans;
    }
}