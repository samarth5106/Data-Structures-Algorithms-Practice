class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int n = adj.size();
        int[] colors = new int[n]; // 0 means uncolored
        return solve(0, adj, colors, m, n);
    }

    private boolean solve(int node, ArrayList<ArrayList<Integer>> adj, int[] colors, int m, int n) {
        // Base case: all vertices are colored
        if (node == n) {
            return true;
        }

        // Try assigning colors from 1 to m
        for (int c = 1; c <= m; c++) {
            if (isSafe(node, adj, colors, c)) {
                colors[node] = c; // Assign color

                // Recur for the next vertex
                if (solve(node + 1, adj, colors, m, n)) {
                    return true;
                }

                colors[node] = 0; // Backtrack
            }
        }

        return false;
    }

    private boolean isSafe(int node, ArrayList<ArrayList<Integer>> adj, int[] colors, int col) {
        for (int neighbor : adj.get(node)) {
            if (colors[neighbor] == col) {
                return false;
            }
        }
        return true;
    }
}
