class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        // code here
        Queue<Integer> q=new LinkedList<>();
        q.add(0);
        int[] visited=new int[adj.size()];
        visited[0]=1;
        int level=0;
        if(x==0) return 0;
        while(!q.isEmpty()){
           
            int sz=q.size();
            level++;
            while(sz-->0){
                int nd=q.remove();
                for(int i=0;i<adj.get(nd).size();i++){
                int nei=adj.get(nd).get(i);
                if(nei==x) return level;
                if(visited[nei]==0){
                    visited[nei]=1;
                    q.add(nei);
                }

            }
            }
           
        }

        return -1;
    }
}
