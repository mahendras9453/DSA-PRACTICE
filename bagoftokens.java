// leetcode 948 Bag of tokens
class Solution {
    public int bagOfTokensScore(int[] tokens, int p) {
        int count=0;
        Arrays.sort(tokens);
        int left=0;
        int right=tokens.length-1;
        int max=0;
        while(left<=right){
            if(p>=tokens[left]){
                p-=tokens[left];
                count++;
                left++;
                max=Math.max(count,max);
            }
            else if( count>=1){
                p+=tokens[right];
                right--;
                count--;
            }
            else break;
        }
      
         return max;
    }
}