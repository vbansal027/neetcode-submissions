class Solution {

    private boolean hasCycle(int node, ArrayList<Integer>[] adjList, Set<Integer> visited) {

        if (visited.contains(node)) {
            // cycle detected
            return true;
        }

        // add currrent node in visited set
        visited.add(node);

        // DFS traverse of all neighbors from current node
        if (adjList[node] != null) {
            for (int nhbr : adjList[node]) {
                if (hasCycle(nhbr, adjList, visited)) {
                    return true;
                }
            }
        }


        // no cycle found from current node 
        // clear the adjlist for current node
        // and mark as un-visited
        adjList[node] = null;
        visited.remove(node);

        return false;

    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        
        ArrayList<Integer>[] adjList = new ArrayList[numCourses];

        for (int i=0; i<prerequisites.length; i++) {
            int v = prerequisites[i][0];
            int e = prerequisites[i][1];

            if (adjList[v] == null) {
                adjList[v] = new ArrayList<Integer>();
            }

            adjList[v].add(e);
        }

        Set<Integer> visited = new HashSet<Integer>();

        for (int i=0; i<numCourses; i++) {
            if (adjList[i] != null && hasCycle(i, adjList, visited)) {
                return false;
            }
        }

        return true;
    }
}
