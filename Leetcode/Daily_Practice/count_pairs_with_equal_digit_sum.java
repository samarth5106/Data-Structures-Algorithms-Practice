class Solution {
    int sum(int val){
        if(val==0) return 0;
        int sum=0;
        while(val!=0){
            sum+=val%10;
            val=val/10;
        }
        return sum;
    }
    public long countPairs(int[] nums, int d) {
        long cnt=0;
        
       // int j=d;
        int n=nums.length;
        int[] sumarr=new int[n];
        
        for(int i=0;i<n;i++){
            sumarr[i]=sum(nums[i]);
        }
        int i=0;
        int[] freq=new int[82];
        for(int j=d;j<n;j++){
            freq[sumarr[j-d]]++;
            cnt+=freq[sumarr[j]];
        }
       // reutrn cnt;
        
        return cnt;
        
    }
}
