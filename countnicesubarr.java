// leetcode 1248 count nice sub arr
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
       HashMap<Integer,Integer> map= new HashMap<>();

        int n= nums.length;
        int result=0;
        int curr=0;
        map.put(0,1);
  for(int num : nums){
    curr+=num%2;
    if(map.containsKey(curr-k)) result +=map.get(curr-k);
    map.put(curr, map.getOrDefault(curr,0)+1);

  }
  return result;
    }
}