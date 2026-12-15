class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> result = new ArrayList<>();

        int r = land.length;
        int c = land[0].length;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {

                // Check if this is the top-left corner
                if (land[i][j] == 1 &&
                    (i == 0 || land[i - 1][j] == 0) &&
                    (j == 0 || land[i][j - 1] == 0)) {

                    int r2 = i;
                    int c2 = j;

                    // Find the bottom row
                    while (r2 + 1 < r && land[r2 + 1][j] == 1) {
                        r2++;
                    }

                    // Find the rightmost column
                    while (c2 + 1 < c && land[i][c2 + 1] == 1) {
                        c2++;
                    }

                    // Store all four coordinates
                    result.add(new int[]{i, j, r2, c2});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}