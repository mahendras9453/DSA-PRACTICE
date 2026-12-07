//leetcode 1991 Find the middle index of arr
class Solution {
    public int findMiddleIndex(int[] nums) {
        int n= nums.length;
        int tsum=0;
        for(int num : nums){
            tsum+=num;
        }
        int leftsum=0;
        for(int i=0;i<n;i++){
            int rightsum=tsum-leftsum-nums[i];
            if(rightsum==leftsum) return i;
            leftsum+=nums[i];

        }
        return -1;
    }
}