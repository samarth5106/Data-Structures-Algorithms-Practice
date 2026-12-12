class Solution {
    public long maxProduct(int[] nums) {
       // /any three elmnt ka prdct
       // 
       //long ans;
       //if all positive then replace smalest with 1e5
       //if all neg replace smallest absolute number with 1e5

       // if all 0 return 0
    
       
        int zr=0;
       int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]<0){
                nums[i]=-1*nums[i];
            }
            if(nums[i]==0) zr++;
        }
        if(n==zr||n-1==zr) return 0;
        Arrays.sort(nums);
        long v1=nums[n-1];
        long v2=nums[n-2];
        long ans=v1*v2*100000;
        return ans;
        

        
    }
}
