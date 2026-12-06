// leetcode 56 merge interval
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,Comparator.comparingInt(i-> i[0]));
        List<int[]> list= new ArrayList<>();
        int[] interval=intervals[0];
        list.add(interval);
        for(int[] newinterval : intervals){
            if(newinterval[0]<=interval[1]){
                interval[1]=Math.max(interval[1],newinterval[1]);
            }
            else{
                interval=newinterval;
                list.add(interval);
            }
        }
        return list.toArray(new int[list.size()][]);
    }
}