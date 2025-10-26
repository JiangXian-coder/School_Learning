package first;

import java.util.Scanner;

public class first {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入数字个数 n: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("输入错误：n 必须大于 0");
            return;
        }

        System.out.print("输入第 1 个数字: ");
        int firstNum = scanner.nextInt();
        int min = firstNum;
        int max = firstNum;

        for (int i = 2; i <= n; i++) {
            System.out.print("输入第 " + i + " 个数字: ");
            int num = scanner.nextInt();

            if (num < min) {
                min = num;
            }

            if (num > max) {
                max = num;
            }
        }

        System.out.println("最小值: " + min);
        System.out.println("最大值: " + max);

    }
}
