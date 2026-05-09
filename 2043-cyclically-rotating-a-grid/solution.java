class Solution {
    public int[][] rotateGrid(int[][] grid, int k) {

        int m = grid.length;
        int n = grid[0].length;

        int layers_no = Math.min(m, n) / 2;

        for (int layer = 0; layer < layers_no; layer++) {

            int top = layer;
            int left = layer;
            int bottom = m - layer - 1;
            int right = n - layer - 1;

            int perimeter =
                    2 * (bottom - top + right - left);

            int rotate = k % perimeter;

            while (rotate-- > 0) {

                int temp = grid[top][left];

                for (int j = left; j < right; j++) {
                    grid[top][j] = grid[top][j + 1];
                }

                for (int i = top; i < bottom; i++) {
                    grid[i][right] = grid[i + 1][right];
                }

                for (int j = right; j > left; j--) {
                    grid[bottom][j] = grid[bottom][j - 1];
                }

                for (int i = bottom; i > top + 1; i--) {
                    grid[i][left] = grid[i - 1][left];
                }

                grid[top + 1][left] = temp;
            }
        }

        return grid;
    }
}
