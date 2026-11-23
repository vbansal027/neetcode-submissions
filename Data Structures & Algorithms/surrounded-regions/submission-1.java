class Solution {

    private void dfs(char[][] board, int x, int y, char id) {
        if (x < 0 || y < 0 || x >= board.length || y >= board[x].length // out of bounds
            || board[x][y] == id // visted
            || board[x][y] != 'O' // not the cell we need
        ) {
            return;
        }

        // mark it as visited and run dfs from here
        board[x][y] = id;
        dfs(board, x+1, y, id);
        dfs(board, x-1, y, id);
        dfs(board, x, y+1, id);
        dfs(board, x, y-1, id);

        return;
    }

    public void solve(char[][] board) {
        char id = '#';

        for (int i=0; i<board.length; i++) {
            for (int j=0; j<board[i].length; j++) {
                if (board[i][j] == 'O') {
                    if (i==0 || j==0 || i==board.length-1 || j==board[i].length-1) {
                        dfs(board, i, j, id);
                    }
                }
            }
        }

        for (int i=0; i<board.length; i++) {
            for (int j=0; j<board[i].length; j++) {
                if (board[i][j] == '#') {
                    board[i][j] = 'O';
                } else if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }

        return;
    }
}
