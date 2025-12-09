package algo;

public class MaxSquareAreaOptimal {

    public static void main(String[] args) {
        int[][] matrix = {
                {0,1,1,0,1},
                {1,1,0,1,0},
                {0,1,1,1,0},
                {1,1,1,1,0},
                {1,1,1,1,1},
                {0,0,0,0,0}
        };
        System.out.println("Max area = " + maxSquareArea(matrix));
    }

    public static int maxSquareArea(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }

        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] dp = new int[rows][cols];
        int maxSide = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == 1) {
                    if (i == 0 || j == 0) {
                        dp[i][j] = 1; // first row/col
                    } else {
                        dp[i][j] = 1 + Math.min(dp[i-1][j],
                                Math.min(dp[i][j-1], dp[i-1][j-1]));
                    }
                    maxSide = Math.max(maxSide, dp[i][j]);
                }
            }
        }

        return maxSide * maxSide; // area of largest square
    }

    static int maxSquareRecur(int i, int j, int[][] mat, int[] ans) {

        System.out.println("1- i,j=" + i+","+j);
        // Return 0 for invalid cells
        if (i < 0 || i == mat.length || j < 0 || j == mat[0].length)
            return 0;

        // Find the side of square for right, bottom,
        // and diagonal cells.
        int right = maxSquareRecur(i, j + 1, mat, ans);
        int down = maxSquareRecur(i + 1, j, mat, ans);
        int diagonal = maxSquareRecur(i + 1, j + 1, mat, ans);

        System.out.println(" 2- i,j=" + i+","+j +" right="+right+" down="+down+" diagonal="+diagonal);
        // If mat[i][j]==0, then square cannot
        // be formed.
        if (mat[i][j] == 0) return 0;

        // Side of square will be
        int val = 1 + Math.min(right, Math.min(down, diagonal));
        ans[0] = Math.max(ans[0], val);

        System.out.println("  3- val=" + val+" ans[0]="+ans[0]);
        return val;
    }

    static int maxSquare(int[][] mat) {
        int[] ans = {0};
        maxSquareRecur(0, 0, mat, ans);
        return ans[0] * ans[0];
    }


    public static int maxAreaLand(int[][] arr) {
            int area =0;
            for(int i=0;i<arr.length;i++){
                for(int j=0;j<arr[0].length;j++){
                    if(arr[i][j]==1){
                        area = Math.max(area, caclArea(arr,i,j));
                    }
                }
            }
            return area;
        }

        public static int caclArea(int arr[][], int i, int j){
            if(i<0 || i>=arr.length || j<0 || j>=arr[0].length || arr[i][j]==0){
                return 0;
            }

            int area =1; // default for cell, size =1
            arr[i][j]=0; // mark it 0 so not calculated again in recursion
            area+= caclArea(arr, i-1, j);
            area+= caclArea(arr, i+1, j);
            area+= caclArea(arr, i, j+1);
            area+= caclArea(arr, i, j-1);

            return area;
        }

    public static int maximalSquare(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }

        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] dp = new int[rows + 1][cols + 1];
        int maxSide = 0;

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                if (matrix[i - 1][j - 1] == '1') {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j], Math.min(dp[i][j - 1], dp[i - 1][j - 1]));
                    maxSide = Math.max(maxSide, dp[i][j]);
                }
            }
        }
        return maxSide * maxSide;
    }

}
