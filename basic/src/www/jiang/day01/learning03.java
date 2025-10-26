package www.jiang.day01;

import java.util.Scanner;

public class learning03 {
    public static void main(String[] args) {
        int inLength,inWide;
        Scanner sc = new Scanner(System.in);
        System.out.println("输入长：");
        inLength = sc.nextInt();
        System.out.println("输入宽：");
        inWide = sc.nextInt();
        ;
        System.out.println("周长："+getPerimeter(inLength,inWide));
    }

    public static int getPerimeter(int length,int wide) {
        int perimeter = (length+wide) * 2;
        return perimeter;
    }

}
