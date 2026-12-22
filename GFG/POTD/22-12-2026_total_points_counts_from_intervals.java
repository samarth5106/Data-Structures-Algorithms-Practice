class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        // code here
        int[] ans=new int[n];
        for(int i=0;i<intervals.length;i++){
            ans[intervals[i][0]]+=intervals[i][2];
            if(intervals[i][1]+1<n){
                ans[intervals[i][1]+1]-=intervals[i][2];
            }
        }
        int sum=ans[0];
        for(int i=1;i<n;i++){
            sum+=ans[i];
            ans[i]=sum;
            
        }
        return ans;
    }
}
