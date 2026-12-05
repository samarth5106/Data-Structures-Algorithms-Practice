class Solution {

    void dfs1(int nd,ArrayList<ArrayList<Integer>> adj,int[] visited,ArrayList<Integer> order){

        visited[nd]=1;

        for(int i=0;i<adj.get(nd).size();i++){
            int nei=adj.get(nd).get(i);

            if(visited[nei]==0){
                dfs1(nei,adj,visited,order);
            }
        }

        order.add(nd);
    }

    void dfs2(int nd,ArrayList<ArrayList<Integer>> adj,int[] visited){

        visited[nd]=1;

        for(int i=0;i<adj.get(nd).size();i++){
            int nei=adj.get(nd).get(i);

            if(visited[nei]==0){
                dfs2(nei,adj,visited);
            }
        }
    }

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {

        int n=adj.size();
        int[] visited=new int[n];

        ArrayList<Integer> order=new ArrayList<>();

        // First DFS
        for(int i=0;i<n;i++){
            if(visited[i]==0){
                dfs1(i,adj,visited,order);
            }
        }

        // Reverse graph
        ArrayList<ArrayList<Integer>> adj2=new ArrayList<>();

        for(int i=0;i<n;i++){
            adj2.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<adj.get(i).size();j++){
                int nei=adj.get(i).get(j);
                adj2.get(nei).add(i);
            }
        }

        // Second DFS
        Arrays.fill(visited,0);

        int cnt=0;

        for(int i=order.size()-1;i>=0;i--){
            int nd=order.get(i);

            if(visited[nd]==0){
                dfs2(nd,adj2,visited);
                cnt++;
            }
        }

        return cnt;
    }
}
