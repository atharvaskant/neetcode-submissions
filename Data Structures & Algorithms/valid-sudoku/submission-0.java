class Solution {
    public boolean isValidSudoku(char[][] board) {

        Map<Integer, Set<Integer>> row = new HashMap<>();
        Map<Integer, Set<Integer>> col = new HashMap<>();
        Map<Integer, Set<Integer>> grid = new HashMap<>();


        for(int i=0;i<9;i++) {
            for(int j=0;j<9;j++) {

                int g = (i/3) * 3 + j/3;

                if(board[i][j] != '.') {
                    int curr = board[i][j] - '0';

                    row.computeIfAbsent(i, k -> new HashSet<>());
                    col.computeIfAbsent(j, k -> new HashSet<>());
                    grid.computeIfAbsent(g, k -> new HashSet<>());

                    if(row.get(i).contains(curr) ||
                        col.get(j).contains(curr) ||
                        grid.get(g).contains(curr)) {
                            return false;
                        }

                    row.get(i).add(curr);
                    col.get(j).add(curr);
                    grid.get(g).add(curr);
                }

            }
        }

        return true;


    }
}
