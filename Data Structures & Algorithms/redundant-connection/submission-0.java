class Solution {
    /**
        DFS based cycle detection solution
        once we detect a cycle we know there is only 1 cycle
        so we keep a track of all the edges (or vertices) in this cycle
        and then from the set of edges given to us we iterate backwards
        to find the first edge that belongs to this cycle
    **/

    private int findCycle(int s, int p, List<Integer>[] adj, boolean path[], Set<Integer> cycNodes) {

        path[s] = true;

        int c = -1;

        for (int v : adj[s]) {

            if (v == p) continue;

            if (!path[v]) {
                c = findCycle(v, s, adj, path, cycNodes);
            } else {
                c = v;
            }

            if (c != -1) {
                // un-mark this node to indicate visited on way back
                path[s] = false;

                // add current node to the cycle if cycle node found but not yet re-visited
                if (s==c || path[c]) {
                    cycNodes.add(s);
                }

                // return from this point as we don't need to process further paths from this node
                return c;
            }
        }

        path[s] = false;

        return c;

    }
    public int[] findRedundantConnection(int[][] edges) {
        
        ArrayList<Integer>[] adj = new ArrayList[edges.length+1];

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

        Set<Integer> cycleNodes = new HashSet();
        boolean[] path = new boolean[edges.length+1];

        int c = findCycle(1, -1, adj, path, cycleNodes);
        
        for (int i=edges.length-1; i>-1; i--) {
            int u = edges[i][0];
            int v = edges[i][1];

            if (cycleNodes.contains(u) && cycleNodes.contains(v)) {
                return new int[]{u, v};
            }
        }

        return new int[]{-1, -1};
    }
}
