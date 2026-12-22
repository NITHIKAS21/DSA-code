class Pair{
    int row;
    int col;
    Pair(int row, int col){
        this.row = row;
        this.col = col;
    }
}


class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int ans = 0;
        Queue<Pair> q = new LinkedList<>();
        int fresh = 0;
        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};
        int[][] vis = new int[n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 2){
                    q.offer(new Pair(i,j));
                }
                else if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }
        if(fresh == 0) return 0;
        while(!q.isEmpty()){
            ans++;
            int s = q.size();
            for(int i = 0; i < s; i++){
                int row = q.peek().row;
                int col = q.peek().col;
                q.poll();
                for(int j = 0; j < 4; j++){
                    int new_row = row + drow[j];
                    int new_col = col + dcol[j];
                    if(new_row >= 0 && new_col >= 0 && new_row < n && new_col < m && vis[new_row][new_col] == 0 && grid[new_row][new_col] == 1){
                        q.offer(new Pair(new_row, new_col));
                        vis[new_row][new_col]=1;
                        fresh--;
                    }
                }
            }

        }
        return fresh==0?ans-1:-1;
    }
}