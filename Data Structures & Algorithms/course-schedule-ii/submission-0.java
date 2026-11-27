class Solution {

    private boolean hasCycle(List<Integer>[] adj, int[] colour, List<Integer> order, int s) {

        // mark s as discoverd so update colour to 1
        colour[s] = 1;

        if (adj[s] != null) {
            for (int v : adj[s]) {
                if (colour[v] == 1) {   // BACK edge : denotes cycle
                    return true;
                } else if (colour[v] == -1) {   // CROSS / FORWARD edge
                    continue;
                } else if (hasCycle(adj, colour, order, v)) {
                    return true;
                }
            }
        }
        
        // mark s as completed so update colour to -1
        colour[s] = -1;

        // add to order
        order.add(s);

        // no cycle found
        return false;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        
        List<Integer>[] adj = new ArrayList[numCourses];

        for (int i=0; i<prerequisites.length; i++) {
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];

            if (adj[u] == null) {
                adj[u] = new ArrayList<Integer>();
            }

            adj[u].add(v);
        }

        /**
        colour each vertex
        0 - yet to visit
        1 - vistied but all neighbors not exhausted
        -1 - processing completed entirely
        **/
        int[] colour = new int[numCourses];
        List<Integer> order = new ArrayList<Integer>();

        for (int i=0; i<numCourses; i++) {
            colour[i] = 0;
        }

        for (int i=0; i<numCourses; i++) {
            if (colour[i] == 0) {
                // run dfs to update colours and add to final list
                if (hasCycle(adj, colour, order, i)) {
                    order.clear();
                    break;
                }
            }
        }

        // Replace: return order.toArray(new Integer[0]);
        int[] result = new int[order.size()];
        for (int i = 0; i < order.size(); i++) {
            result[i] = order.get(i);
        }
        return result;
    }
}
