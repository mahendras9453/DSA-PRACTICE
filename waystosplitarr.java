// leetcode Number of ways to split arr
class Solution {
    public int waysToSplitArray(int[] nums) {
       long tsum=0;
        for(int num : nums){
            tsum+=num;
        }
        int count=0;
        long lsum=0;
        for(int i=0;i<nums.length-1;i++){
             lsum+=nums[i];
        long rsum=tsum-lsum;
        if(lsum>=rsum) count++;
        
       
        }
        return count;
    }
}