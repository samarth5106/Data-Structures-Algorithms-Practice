class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int[] ans=new int[nums.length];
        //prefix sum check =O(n)
        long sum=0;
       
        boolean isit=false;
        boolean eq=true;
        for(int x:nums){
            sum+=x;
            if(x!=nums[0])eq=false;
            if(sum==k) isit=true;
        }
        if(!isit) return nums;
        int n=nums.length;

        if(eq&&(k/nums[0])<=n) return new int[0]; 

        if(sum==k){
            int[] ret=new int[0];
            return ret;
            
        }
        //if(sum<k) return nums;
        //if all elmnt eql -> already handeled in taht for each loop
        
        // given 4 2 1 3 k=7
        // 2 4 6 3 3 k=15
        // 3 3 4 6 2
        // 3 3 6 4 2

        // 2 3 3 3 k=5
        // 3 3 3 2

        //2 4 2 2 k=6
        //2 2 2 4 

        // map
        // 2 ptr
        //sort
        //BS

        int i=0;
        sum=0;
        // while(i<n){
        //     if(sum+nums[i]==k){
        //         int temp=nums[i+1];
        //         //kya pta aage vale elements duplicate ho
        //         int j= i;
        //         while(j<n&&nums[j]==nums[i]) j++;
        //         if(j<n){
        //             temp=nums[j];
        //             nums[j]=nums[i];
        //             nums[i]=temp;
        //         }
        //         else{
        //             //means i se end tk sb element same hai
        //             //so we will change back elements from i
        //            // int p=i-1;
        //             // if p<0
                  

        //             // so we need to change seq frm start
        //             //reverse
        //             // int p=0;
        //             // while(p<n){
        //             //     temp=nums[n-p-1];
        //             //     nums[n-p-1]=nums[p];
        //             //     nums[p]=temp;
        //             //     p++;
        //             // }
        //             // but reversing cant be trusted

        //             int p=i-1;
        //             //if p<0
        //             // 0 to p tak ke kuch swapping krne honge by involving new elements
        //             // from i to n
        //             // temp=nums[n-p-1];
        //             // nums[n-p-1]=nums[p];
        //             // nums[p]=temp;
        //             // p--;


        //         }
                
        //     }
        //     sum+=nums[i];
        //     i++;

        // }

        Arrays.sort(nums);
        int j=n-1;
        while(i<n){
            if(sum+nums[i]==k){
            
                     while(j>i&&nums[j]==nums[i]) j--;
                     if(j==i){
                        //ith ko kuch nhi kr skte move back
                        j=i+1;
                        i--;
                     }
                
                int temp=nums[j];
                nums[j]=nums[i];
                nums[i]=temp;
            }
            sum+=nums[i];
            i++;
        }
        
        
      
        
        return nums;
        
    }
}
