class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
    int n = matrix[0].length;
    
    // 1. Create checklists
    boolean[] rowCheck = new boolean[m];
    boolean[] colCheck = new boolean[n];

    // 2. Mark the checklists (The Scout)
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            if (matrix[i][j] == 0) {
                rowCheck[i] = true;
                colCheck[j] = true;
            }
        }
    }

    // 3. Update matrix based on checklists (The Builder)
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            if (rowCheck[i] || colCheck[j]) {
                matrix[i][j] = 0;
            }
        }
    }
    }
}
