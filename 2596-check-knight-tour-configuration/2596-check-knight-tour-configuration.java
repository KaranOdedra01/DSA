class Solution {
    public boolean checkValidGrid(int[][] grid) {
        int n = grid[0].length;
        int m = grid.length;
        if(grid[0][0] != 0) return false;

       return solve(grid,0,0,m,n,0);
    }

    public boolean solve(int[][] arr,int r,int c,int m,int n,int val){
        if (arr[r][c] != val) {
            return false;
        }
        if (val == (n * n) - 1) {
            return true;
        }

        if (r - 2 >= 0 && c + 1 < n && solve(arr, r - 2, c + 1, m, n, val + 1)) 
        {
            return true;
        }
        if (r - 2 >= 0 && c - 1 >= 0 && solve(arr, r - 2, c - 1, m, n, val + 1))
        {
             return true;
        }
        if (r + 2 < m && c + 1 < n && solve(arr, r + 2, c + 1, m, n, val + 1)){
            return true;
        } 
        if (r + 2 < m && c - 1 >= 0 && solve(arr, r + 2, c - 1, m, n, val + 1)) 
        {
            return true;
        }
        if (r - 1 >= 0 && c + 2 < n && solve(arr, r - 1, c + 2, m, n, val + 1)) 
        {
            return true;
        }
        if (r + 1 < m && c + 2 < n && solve(arr, r + 1, c + 2, m, n, val + 1)) {
            return true;
        }
        if (r + 1 < m && c - 2 >= 0 && solve(arr, r + 1, c - 2, m, n, val + 1)) 
        {
            return true;
        }
        if (r - 1 >= 0 && c - 2 >= 0 && solve(arr, r - 1, c - 2, m, n, val + 1)) 
        {
            return true;
        } 
        return false;
    }
}