
    // long dfs(ArrayList<ArrayList<Integer>> adj, int current, int v){
    //     if(current==v) return 1;
    //     long ans=0;
    //     for(int i=0;i<adj.get(current).size();i++){
    //         ans+=dfs(adj,adj.get(current).get(i),v);
    //     }
    //     return ans;
    // }
   class Solution {
       int dfs(ArrayList<ArrayList<Integer>> adj,int current,int v,int[] dp){
           if(current==v) return 1;

           if(dp[current]!=-1) return dp[current];

           dp[current]=0;
            long ways=0;
           for(int i=0;i<adj.get(current).size();i++){
               int next=adj.get(current).get(i);
               ways=(ways+dfs(adj,next,v,dp))%((int)(1e9)+7);
           }

           return dp[current]=(int)ways;
       }

       public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
           if(u==v) return 1;

           int n=adj.size();
           int[] dp=new int[n];
           Arrays.fill(dp,-1);

           return dfs(adj,u,v,dp);
       }
   }
