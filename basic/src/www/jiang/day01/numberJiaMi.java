package www.jiang.day01;

import java.util.Scanner;

public class numberJiaMi {
    public static void main(String[] args) {
        int number;
        System.out.println("请输入待解密的数字:");
        Scanner sc = new Scanner(System.in);
        number = sc.nextInt();
//        int num_encry = encryption(number);
//        System.out.println("加密后的结果为:" + num_encry);
        readKey(number);
    }

    //加密
    public static int encryption(int number) {
        int weishu = 0;
        int num1 = number;
        int num2 = number;
        while (num1 != 0) {
            num1 = num1 / 10;
            weishu++;
        }

        //数字拆分为数组
        int[] oriArr = new int[weishu];
        int ge;
        int index = weishu - 1;
        while ((num2 != 0) && (index >= 0)) {
            ge = num2 % 10;
            oriArr[index] = ge;
            num2 = num2 / 10;
            index--;
        }

        //  +5
        int[] secArr = copyArr(oriArr);
        for (int i = 0; i < oriArr.length; i++) {
            secArr[i] = secArr[i] + 5;
        }
        //  %10
        int[] thirdArr = copyArr(secArr);
        for (int i = 0; i < thirdArr.length; i++) {
            thirdArr[i] = thirdArr[i] % 10;
        }
        //  反转数字
        int[] fourthArr = copyArr(thirdArr);
        for (int i = 0, j = fourthArr.length - 1; i < j; i++, j--) {
            int temp = fourthArr[i];
            fourthArr[i] = fourthArr[j];
            fourthArr[j] = temp;
        }
        //还原数字形式
        int num = 0;
        for (int i = 0; i < fourthArr.length; i++) {
            num = num * 10 + fourthArr[i];
        }
        return num;
    }

    //复制数组
    public static int[] copyArr(int[] in_oriArr) {
        int sec_length = in_oriArr.length;
        int[] secArr = new int[sec_length];
        for (int i = 0; i < sec_length; i++) {
            secArr[i] = in_oriArr[i];
        }
        return secArr;
    }

    //解密(readKey表示解密)
    public static void readKey(int number)
    {
        int weishu = 0;
        int num1 = number;
        int num2 = number;
        while (num1 != 0) {
            num1 = num1 / 10;
            weishu++;
        }

        //数字拆分为数组
        int[] oriArr = new int[weishu];
        int ge;
        int index = weishu - 1;
        while ((num2 != 0) && (index >= 0)) {
            ge = num2 % 10;
            oriArr[index] = ge;
            num2 = num2 / 10;
            index--;
        }

        //逆反转
        int[] secArr = copyArr(oriArr);
        for(int i = 0,j = secArr.length-1;i < j;i++,j--){
            int temp = secArr[i];
            secArr[i] = secArr[j];
            secArr[j] = temp;
        }
        //  反%10

    }
}
