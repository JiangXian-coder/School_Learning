package www.jiang.day01;

import java.util.Scanner;

public class learning02 {
    public static void main(String[] args) {
        int [] arr = new int[10];
        Scanner sc = new Scanner(System.in);
        for(int i = 0;i < arr.length;i++)
        {
            System.out.println("请输入一个数字：");
            int num = sc.nextInt();
            arr[i] = num;

        }
        for (int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i]);
        }
    }
}
