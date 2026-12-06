// leetcode dublicate number
class Solution {
    public int findDuplicate(int[] nums) {
        int slow=0,fast=0;
        do{
            slow=nums[slow];
            fast=nums[nums[fast]];
        }
        while(slow!=fast);
        int p=0;
        while(slow!=p){
            p=nums[p];
            slow=nums[slow];
        }
        return p;
        
    }
}