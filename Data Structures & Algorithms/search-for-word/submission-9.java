class Solution {
    private boolean found;
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] != word.charAt(0))  continue;
                dfs(word, 0, board, i, j);
            }
        }       
        return found;
    }

    private void dfs (String word, int index, char[][] board, int r, int c) {
        if (index == word.length()) {
            found = true;
            return;
        }

        if (r >= board.length || r < 0 || c >= board[0].length || c < 0 || board[r][c] != word.charAt(index))  return;

        char temp = board[r][c];
        board[r][c] = '#';

        for (int[] dir : DIRS) {
            int newR = r + dir[0];
            int newC = c + dir[1];
            dfs(word, index + 1, board, newR, newC);
        }

        board[r][c] = temp;
    }
}
