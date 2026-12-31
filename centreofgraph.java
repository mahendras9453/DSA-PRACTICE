// leetcode 1791 find the centre of grpah
class Solution {
    public int findCenter(int[][] edges) {
      
       Set<Integer> set= new HashSet<>();
     set.add(edges[0][0]);
     if(set.contains(edges[0][1])) return edges[0][1];
     else set.add(edges[0][1]);
      if(set.contains(edges[1][0])) return edges[1][0];
     else set.add(edges[1][0]);
      if(set.contains(edges[1][1])) return edges[1][1];
     else set.add(edges[1][1]);
     return 0;
    }
}