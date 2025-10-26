package stringPractice;

import java.util.Scanner;

public class learning06 {
    public static void main(String[] args) {
        //数组转字符串
        int[] numArr = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入5个数字:");
        for (int i = 0; i < numArr.length; i++) {
            int num = sc.nextInt();
            numArr[i] = num;
        }
        String str = getToString(numArr);
        System.out.println(str);

    }
    public static String getToString(int[] number)
    {
        StringBuilder str = new StringBuilder();
        str.append("[");
        for (int i = 0; i < number.length; i++) {
            if(i == number.length-1)
            {
                str.append(number[i]);
            }
            else{
                str.append(number[i]).append(",");
            }
        }
        str.append("]");
        return str.toString();
    }
}
