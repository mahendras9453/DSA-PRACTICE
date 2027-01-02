// leetcode 1796 second largest number in string
class Solution {
    public int secondHighest(String s) {
        int n= s.length();
        PriorityQueue<Integer> mh= new PriorityQueue<>();

      for(char c : s.toCharArray()){
        if(Character.isDigit(c)){
           
           int num=c-'0';
           if(!mh.contains(num)) mh.offer(num);
            if(mh.size()>2) mh.poll();

           
         
        }
     
      }
      return mh.size()==2 ? mh.peek() : -1;
       
    }
}