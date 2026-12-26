class Solution {
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        boolean[][] board = new boolean[8][8];

        for(int[] q : queens){
            board[q[0]][q[1]] = true;

        }
        List<List<Integer>> result = new ArrayList<>();

        int[][] directions = { {-1,0}, {1,0}, {0,-1}, {0,1}, {-1,-1}, {-1,1}, {1,-1}, {1,1}};
        
        for(int[] d : directions){
            int r = king[0]+d[0];
            int c = king[1]+d[1];

            while(r >= 0 && r < 8 && c >= 0 && c < 8){
                if(board[r][c]){
                    result.add(Arrays.asList(r,c));
                    break;
                }

                r += d[0];
                c += d[1];
            }
        }
        return result;
    }
}