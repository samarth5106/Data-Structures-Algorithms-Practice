class Solution{
    boolean dfs(int nd,ArrayList<ArrayList<Integer>> adj,int[] visited){
        visited[nd]=1;
        for(int i=0;i<adj.get(nd).size();i++){
            int nei=adj.get(nd).get(i);
            if(visited[nei]==0){
                if(dfs(nei,adj,visited))return true;
            }
            else if(visited[nei]==1)return true;
        }
        visited[nd]=2;
        return false;
    }
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj){
        int n=adj.size();
        int[] visited=new int[n];
        for(int i=0;i<n;i++){
            if(visited[i]==0){
                if(dfs(i,adj,visited))return true;
            }
        }
        return false;
    }
}
