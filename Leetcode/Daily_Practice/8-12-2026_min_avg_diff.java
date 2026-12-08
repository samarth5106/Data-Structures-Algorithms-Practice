class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] pref=new long[n];
        
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            pref[i]=sum;
        }
        
        long mini=Integer.MAX_VALUE;
        int idx=-1;
        for(int i=0;i<n;i++){
           int avg= (int)(pref[i]/(i+1));
           if(n-1-i!=0)avg=(int)(Math.abs(avg-(int)((sum-pref[i])/(n-1-i))));
           if(mini>avg){
            mini=avg;
            idx=i;
           }
        }
        return idx;
    }
}
