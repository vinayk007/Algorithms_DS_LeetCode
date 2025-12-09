package algo;

public class MaxSquareAreaBruteForce {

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
    static int maxSide = 0;

    public static int maxSquareArea(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        // Call Recursively for every cell
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                calcRecursively(matrix, i, j);
            }
        }

        return maxSide * maxSide;
    }

    private static int calcRecursively(int[][] matrix, int i, int j) {
        if (i < 0 || j < 0 || matrix[i][j] == 0)
            return 0; // out of bounds or bad

        int up = calcRecursively(matrix, i - 1, j);
        int left = calcRecursively(matrix, i, j - 1);
        int diag = calcRecursively(matrix, i - 1, j - 1);

        int side = 1 + Math.min(up, Math.min(left, diag));

        maxSide = Math.max(maxSide, side);

        return side;
    }
}
