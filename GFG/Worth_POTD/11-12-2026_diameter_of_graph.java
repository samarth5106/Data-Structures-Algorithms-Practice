class Solution {
    int maxDist = 0;
    int farthestNode = 0;

    void dfs(int nd, int dist, ArrayList<ArrayList<Integer>> adj, int[] visited) {
        visited[nd] = 1;
        
        if (dist > maxDist) {
            maxDist = dist;
            farthestNode = nd;
        }

        for (int neighbor : adj.get(nd)) {
            if (visited[neighbor] == 0) {
                dfs(neighbor, dist + 1, adj, visited);
            }
        }
    }

    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] visited = new int[n];

        // Pass 1: Find one endpoint of the longest path starting from node 0
        maxDist = 0;
        farthestNode = 0;
        dfs(0, 0, adj, visited);

        // Pass 2: Find the longest path starting from that endpoint
        Arrays.fill(visited, 0);
        maxDist = 0;
        dfs(farthestNode, 0, adj, visited);

        return maxDist;
    }
}
