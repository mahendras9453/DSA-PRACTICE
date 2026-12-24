// leetcode 319 bulb switcher 
class Solution {
    public int bulbSwitch(int n) {
    //   int[] arr=new int[n];
    //    for(int i=1;i<=n;i++){
    //     for(int j=i;j<=n;j=j+i ){
    //         if(arr[j-1]==0) arr[j-1]=1;
    //          else arr[j-1]=0;
    //     }
    //    }
    //    int count=0;
    //    for(int num : arr){
    //     if(num==1) count++;
    //    }
    //    return count;
    // >>>>>>> above gives tle;
    return (int) Math.sqrt(n);
    }
}