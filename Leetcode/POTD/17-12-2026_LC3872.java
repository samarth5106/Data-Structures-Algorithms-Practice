class Solution {
    public int longestArithmetic(int[] nums) {
        //number of differences = n-1
        int n=nums.length;
        int[] diff=new int[n-1];
        int idx=0;
        for(int i=1;i<nums.length;i++){
            int dif=(nums[i]-nums[i-1]);
            diff[idx]=dif;
            idx++;
        }
   
        int l=0;
        int r=0;
        int maxi=0;
        while(r<n-1){
            if(diff[r]!=diff[l]){
                maxi=Math.max(r-l+1,maxi);
                l=r;
            }
            r++;
        }
        maxi=Math.max(maxi,r-l+1);
        if(maxi==n) return n;
        maxi++;
    
        for(int i=1;i+1<n;i++){
           int gap=(nums[i+1]-nums[i-1]);
           if(gap%2!=0) continue;
           int d=gap/2;
           if(nums[i]-nums[i-1]==d){
            //means already nums[i] prev element ke sath AP mei hai
            continue;
           }
           //means nums[i] ko replace kia ja skta hai 
           int replacement= nums[i-1]+d;
           //now check krte ki peeche(left) kitn length with common diff d milta hai
           int left=0;
           int len=1;
           for(int le=i-1;le>=1&&nums[le]-nums[le-1]==d;le--){
            len++;
           }
           left=len;
           
           len=1;
           for(int ri=i+2;ri<n&&nums[ri]-nums[ri-1]==d;ri++){
            len++;
           }
           int right=len;
           maxi=Math.max(maxi,left+1+right);
           

        }


        return maxi;

    }
}
