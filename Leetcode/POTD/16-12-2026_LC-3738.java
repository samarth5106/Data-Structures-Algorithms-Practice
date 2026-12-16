class Solution {

    public int longestSubarray(int[] nums) {
       int prevsub=0;
       int maxi=1;
     //  int l=0;
       int n=nums.length;
       int i=0;
       while(i<nums.length){
            
                
                int j=i;
                while(j+1<n&&nums[j]<=nums[j+1])j++;

                int len=j-i+1;
                
                maxi=Math.max(maxi,Math.min(len+1,nums.length));
                   
                    
                    boolean replace=false;
                    if(i+1<nums.length&&i-1>=0){
                        // case 1 curr ko change kru 
                        //i-1 bhi i+1 se chota hona as ew are doing curr=i+1th 
                        if(nums[i-1]<=nums[i+1]){
                          replace=true;
                        }
                        
                        
                    }
                    //case 2 prev ko change kru
                    if(i-2>=0){
                        if(nums[i-2]<=nums[i]){
                            replace=true;
                            //prevsub=0;

                        }
                    }
                    if(replace){
                        maxi=Math.max(maxi,prevsub+len);
                    }
                    prevsub=len;
                    i=j+1;
       }

       return maxi;

    }
}
