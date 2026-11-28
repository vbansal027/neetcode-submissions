class Solution {

    /**
        if a graph is a tree it should satisfy 3 condtions
        - n nodes, n-1 edges
        - no cycles
        - single connected component (this probably gets covered in #1)

        if we run a graph traversal from any node (BFS/DFS) and we find
        - no cycles
        - n-1 total edges
        this should imply it's a tree
    **/


    private boolean hasCycle(int s, int p, List<Integer>[] adj, boolean[] visited) {

        visited[s] = true;

        if (adj[s] != null) {
            for (int i=0; i<adj[s].size(); i++) {
                int v = adj[s].get(i);
                if (v != p && (visited[v] || hasCycle(v, s, adj, visited))) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean validTree(int n, int[][] edges) {
        
        // for a tree, #edges is equal to (#vertices - 1)
        if (edges.length != n-1) {
            return false;
        }

        boolean[] visited = new boolean[n];

        List<Integer>[] adj = new List[n];
        for (int i=0; i<edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            if (adj[u] == null) {
                adj[u] = new ArrayList<Integer>();
            }
            adj[u].add(v);

            if (adj[v] == null) {
                adj[v] = new ArrayList<Integer>();
            }
            adj[v].add(u);
        }

        if (hasCycle(0, -1, adj, visited)) {
            return false;
        } else {
            for (int i=0; i<n; i++) {
                if (!visited[i]) {
                    return false;
                }
            }
        }

        return true;
    }
}
