class Solution {
    // int len(ArrayList<Integer> al){
    //     for(int i=1;i<al.size();i++){
    //         if(!isprime(Math.abs(al.get(i-1)-al.get(i)))){
    //             return 0;
    //         }
    //     }
    //     return al.size();
    // }
    // boolean isprime(int val){
    //     if(val<2) return false;
    //     for(int i=2;i*i<=val;i++){
    //         if(val%i==0) return false;
    //     }
    //     return true;
    // }
    static boolean[] prime;
    static{
        int max=10000000;
        prime=new boolean[max+1];
        Arrays.fill(prime,true);
        prime[0]=false;
        prime[1]=false;
        for(int i=2;i*i<=max;i++){
            //prime[j]=false;
            if(prime[i]){
                for(int j=i*i;j<=max;j+=i){
                    prime[j]=false;
                }
            }
        }
    }
    int solve(int i,int prev,int[] nums,int[][] dp){
        if(i==nums.length){
            return 0;
        }
        
        if(dp[i][prev+1]!=-1) return dp[i][prev+1];
       // al.add(nums[i]);
        //int pick=solve(i+1,nums,al,dp);
       // al.remove(al.size()-1);
        int notpick=solve(i+1,prev,nums,dp);
        int pick=0;
        if(prev==-1||prime[Math.abs(nums[i]-nums[prev])])
        pick=1+solve(i+1,i,nums,dp);
        return dp[i][prev+1]=Math.max(pick,notpick);
        
    }
    public int longestGoodSubsequence(int[] nums) {
        int[] arr=new int[nums.length];
        ArrayList<Integer> al=new ArrayList<>();
        int n=nums.length;
        int[][] dp=new int[nums.length][n+1];
          for(int i=0;i<n;i++){
              Arrays.fill(dp[i],-1);
          }
        int ans=solve(0,-1,nums,dp);
        return ans;
    }
}
