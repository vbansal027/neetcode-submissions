class Solution {

    private final int[][] moves = {
        {1, 0},
        {0, 1},
        {-1, 0},
        {0, -1}
    };

    private void multiSrcBfs(Queue<int[]> q, int[][] h, int[][] visited) {
      while (!q.isEmpty()) {
        int count = q.size();
        for (int i=0; i<count; i++) {
          int[] node = q.poll();
          for (int k=0; k<moves.length; k++) {
            int x = node[0] + moves[k][0];
            int y = node[1] + moves[k][1];
            if (x<0 || y<0 || x >= h.length || y>= h[h.length-1].length // out of bounds
              || visited[x][y]!=0 // already visited
              || h[x][y]<h[node[0]][node[1]] // does not meet height constraint
            ) {
              continue;
            } else {
              visited[x][y] = 1;
              q.add(new int[]{x, y});
            }
          }
        }
      }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> ans = new ArrayList<>();
        int n, m;
        n = heights.length;
        m = heights[n-1].length;

        int[][] pac = new int[n][m];
        int[][] atl = new int[n][m];

        // fill pac and atl
        Queue<int[]> pacQ = new ArrayDeque<>();
        Queue<int[]> atlQ = new ArrayDeque<>();
        for (int c=0; c<m; c++) {
          pac[0][c] = 1;
          atl[n-1][c] = 1;
          pacQ.add(new int[]{0, c});
          atlQ.add(new int[]{n-1, c});
        }
        for (int r=0; r<n; r++) {
          pac[r][0] = 1;
          atl[r][m-1] = 1;
          pacQ.add(new int[]{r, 0});
          atlQ.add(new int[]{r, m-1});
        }
        multiSrcBfs(pacQ, heights, pac);
        multiSrcBfs(atlQ, heights, atl);

        for (int i=0; i<n; i++) {
            for (int j=0; j<m; j++) {
                // if both are reachable at this co-ordinate
                if (pac[i][j] == 1 && atl[i][j] == 1) {
                    ans.add(Arrays.asList(i, j));
                }
            }
        }

        return ans;
    }
}
