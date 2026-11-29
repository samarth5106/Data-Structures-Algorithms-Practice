class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        if (u == v) {
            return 0;
        }

        int n = adj.size();
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        queue.add(u);
        visited[u] = true;
        int edges = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            edges++;

            for (int i = 0; i < size; i++) {
                int curr = queue.poll();

                for (int neighbor : adj.get(curr)) {
                    if (neighbor == v) {
                        return edges;
                    }

                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.add(neighbor);
                    }
                }
            }
        }

        return -1;
    }
}
