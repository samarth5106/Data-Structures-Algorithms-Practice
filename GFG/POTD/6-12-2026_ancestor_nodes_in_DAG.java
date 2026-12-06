class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {
        // Code here
        ArrayList<ArrayList<Integer>> adj2=new ArrayList<>();
          ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
          int n=adj.size();
          for(int i=0;i<n;i++){
              adj2.add(new ArrayList<>());
          }
          
         // int n=adj.size();
          for(int i=0;i<n;i++){
              int nd=i;
              for(int j=0;j<adj.get(nd).size();j++){
                  int nei=adj.get(nd).get(j);
                  // currently = nd->nei
                  
                  // reverse = nd<-nei
                  adj2.get(nei).add(nd);
              }
          }
          
          //Topological Sort
          
          for(int i=0;i<n;i++){
              int nd=i;
             // all nodes encountered during bfs from nd
             // all nodes encountered during dfs from nd
             Queue<Integer> q=new LinkedList<>();
             q.add(nd);
             int[] visited=new int[n];
             visited[nd]=1;
             ArrayList<Integer> subans=new ArrayList<>();
             while(!q.isEmpty()){
                 int rem=q.remove();
                 for(int I=0;I<adj2.get(rem).size();I++){
            
                     int ances=adj2.get(rem).get(I);
                     if(visited[ances]==0){
                     q.add(ances);
                     visited[ances]=1;
                     subans.add(ances);
                     }
                 }
             }
             Collections.sort(subans);
             ans.add(subans);
             
          }
          return ans;
        
    }
}
