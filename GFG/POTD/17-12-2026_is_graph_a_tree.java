class Solution {
    boolean dfs(int nd, int parent,ArrayList<ArrayList<Integer>> adj, int[] visited){
        
        visited[nd]=1;
        for(int i=0;i<adj.get(nd).size();i++){
            int nei=adj.get(nd).get(i);
            if(visited[nei]==1&&nei!=parent) return true;
            if(visited[nei]==0){
                if(dfs(nei,nd,adj,visited)) return true;
            }
        }
        return false;
        
    }
    
    
    public boolean isTree(int V, int[][] edges) {
        // code here
        
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
                for(int i=0;i<V;i++){
                    adj.add(new ArrayList<>());
                }
                for(int[] e:edges){
                    adj.get(e[0]).add(e[1]);
                    adj.get(e[1]).add(e[0]);
                }
        int[] visited=new int[V];
        if(dfs(0,-1,adj,visited)) return false;
        for(int i=1;i<V;i++){
            if(visited[i]==0){
                 return false;
            }
        }
        return  true;
    }
}
