class Solution {
    public boolean exist(char[][] board, String word) {

        int m = board.length;
        int n = board[0].length;

        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(board[i][j] == word.charAt(0)) {
                    if(dfs(board, word, 0, i, j, m, n, 1)) {
                        return true;
                    }
                }
            }
        }

        return false;
        
    }


    boolean dfs(char[][] board, String word, int idx, int i, int j, int m, int n, int match) {


        if(i < 0 || i >= m || j < 0 || j >= n || idx >= word.length() || board[i][j] != word.charAt(idx) || board[i][j] == '#') {
            return false;
        }

        char ch = board[i][j];


        if(match == word.length()) {
            return true;
        }
        if(board[i][j] == word.charAt(idx)) {
            match++;
        }

        
        board[i][j] = '#';

        if(dfs(board, word, idx+1, i+1, j, m, n, match) ||
        dfs(board, word, idx+1, i-1, j, m, n, match) ||
        dfs(board, word, idx+1, i, j+1, m, n, match) ||
        dfs(board, word, idx+1, i, j-1, m, n, match)) {
            return true;
        }


        board[i][j] = ch;

        return false;
    }




}
