class Solution {

    private void runDfs(int s, ArrayList<Integer>[] adj, boolean[] visited) {

        // mark current node as visited
        visited[s] = true;

        // traverse each unvisited neighbor recursively
        if (adj[s] != null) {
            for (Integer u : adj[s]) {
                if (!visited[u]) {
                    runDfs(u, adj, visited);
                }
            }
        }

        return;
    }


    public int countComponents(int n, int[][] edges) {

        // prepare adjList
        ArrayList<Integer>[] adj = new ArrayList[n];
        for (int i=0; i<edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            if (adj[u] == null) {
                adj[u] = new ArrayList();
            }

            adj[u].add(v);

            if (adj[v] == null) {
                adj[v] = new ArrayList();
            }
            adj[v].add(u);
        }

        // create a boolean array to track visited nodes
        boolean[] visited = new boolean[n];

        // call dfs from the first non-visited node
        // increment counter each time we call dfs

        int components = 0;
        for (int i=0; i<n; i++) {
            if (!visited[i]) {
                runDfs(i, adj, visited);
                components++;
            }
        }

        return components;
    }
}
