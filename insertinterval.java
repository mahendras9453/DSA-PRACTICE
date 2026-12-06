// leetcode insert interval
class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
         int n = intervals.length;
        int[][] arr= new int[n+1][2];
        for(int i=0;i<n;i++){
            arr[i]=intervals[i];
        }
        arr[n]= newInterval;
         Arrays.sort(arr,Comparator.comparingInt(i-> i[0]));
        List<int[]> list= new ArrayList<>();
        int[] interval=arr[0];
        list.add(interval);
        for(int[] newinterval : arr){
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