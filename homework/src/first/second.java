package first;

import java.util.Scanner;

public class second {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matrix = new int[4][5];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("输入矩阵[" + i + "][" + j + "]的值: ");
                matrix[i][j] = scanner.nextInt();
            }
        }

        int minValue = matrix[0][0];
        int maxValue = matrix[0][0];
        int minRow = 0;
        int minCol = 0;
        int maxRow = 0;
        int maxCol = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (matrix[i][j] < minValue) {
                    minValue = matrix[i][j];
                    minRow = i;
                    minCol = j;
                }
                if (matrix[i][j] > maxValue) {
                    maxValue = matrix[i][j];
                    maxRow = i;
                    maxCol = j;
                }
            }
        }

        System.out.println("最小值: " + minValue + " 位置: [" + minRow + "][" + minCol + "]");
        System.out.println("最大值: " + maxValue + " 位置: [" + maxRow + "][" + maxCol + "]");

    }
}
