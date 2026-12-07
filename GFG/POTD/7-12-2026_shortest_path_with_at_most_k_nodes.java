class Tuple{
    int nd;
    int cost;
    int count;
    Tuple(int n,int cst,int tot){
        nd=n;
        cost=cst;
        count=tot;
    }
}
class Pair{
    int nd;
    int cst;
    Pair(int v,int w){
        nd=v;
        cst=w;
    }
}
class Solution {
    
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        // code here
        ArrayList<ArrayList<Pair>> adj=new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            int w=edges[i][2];
            Pair pr=new Pair(v,w);
            adj.get(u).add(pr);
        }
        int dist[]=new int[V];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[src]=0;
        Queue<Tuple> q=new LinkedList<>();
        Tuple tp=new Tuple(src,0,0);
        q.add(tp);
        
        while(!q.isEmpty()){
            Tuple tpla=q.remove();
            int nd=tpla.nd;
            int cost=tpla.cost;
            int cnt=tpla.count;
            if(cnt>k) continue;
            for(int i=0;i<adj.get(nd).size();i++){
                int nei=adj.get(nd).get(i).nd;
                int paisa=cost+adj.get(nd).get(i).cst;
                if(paisa<dist[nei]&&cnt<=k){
                    dist[nei]=paisa;
                    Tuple tpl=new Tuple(nei,paisa,cnt+1);
                    q.add(tpl);
                    
                }
            }
        }
        if(dist[dst]==Integer.MAX_VALUE) return -1;
        return dist[dst];
        
        
    }
}
