class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character>[] row = new HashSet[9];
        Set<Character>[] col = new HashSet[9];
        Set<Character>[] box = new HashSet[9];

        for(int i = 0; i < 9; i++){
            row[i] = new HashSet<>();
            col[i] = new HashSet<>();
            box[i] = new HashSet<>();
        }

        for (int r = 0; r < 9; r++){
            for (int c = 0; c < 9; c++){
                char curr = board[r][c];
                if (curr == '.'){
                    continue;
                }
                int boxIndex = (r / 3) * 3 + (c / 3);
                if (row[r].contains(curr)){
                    return false;
                }
                if (col[c].contains(curr)){
                    return false;
                }
                if (box[boxIndex].contains(curr)){
                    return false;
                }
                row[r].add(curr);
                col[c].add(curr);
                box[boxIndex].add(curr);
            }
        }

        return true;
    }
}
