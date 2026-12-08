class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];

        // Min-heap storing {weight, node}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.add(new int[]{0, 0});

        int mstWeight = 0;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int wt = curr[0];
            int u = curr[1];

            if (visited[u]) {
                continue;
            }

            visited[u] = true;
            mstWeight += wt;

            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int edgeWt = edge.get(1);

                if (!visited[v]) {
                    pq.add(new int[]{edgeWt, v});
                }
            }
        }

        return mstWeight;
    }
}
