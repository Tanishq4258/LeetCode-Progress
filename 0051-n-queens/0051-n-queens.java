class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        solve(0, new int[n], res);
        return res;
    }

    private void solve(int r, int[] queens, List<List<String>> res){
        if(r==queens.length){
            List<String> board = new ArrayList<>();
            for(int c: queens){
                char[] row = new char[queens.length];
                Arrays.fill(row, '.');
                row[c] = 'Q';
                board.add(new String(row));
            }
            res.add(board);
            return;
        }

        for(int c=0; c<queens.length;c++){
            if (isValid(queens, r, c)) {
                queens[r] = c; // Overwrites automatically on next loop!
                solve(r + 1, queens, res);
            }
        }    
    }

    private boolean isValid(int[] queens, int r, int c) {
        for (int prevR = 0; prevR < r; prevR++) {
            int prevC = queens[prevR];
            // Same column OR same diagonal (row diff == col diff)
            if (prevC == c || Math.abs(prevR - r) == Math.abs(prevC - c)) {
                return false;
            }
        }
        return true;
    }
}