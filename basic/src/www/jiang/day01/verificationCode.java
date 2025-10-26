package www.jiang.day01;

import java.util.Random;

public class verificationCode {
    public static void main(String[] args) {
        char[] letter = new char[52];
        for (int i = 0; i < letter.length; i++) {
            if (i <= 25) {
                letter[i] = (char) (97 + i);
            } else {
                letter[i] = (char) (65 + i - 26);
            }

        }
        //随机索引的范围0~51
        Random rand = new Random();
        int index;
        //字符串验证码
        String code = "";

        for (int i = 1; i <= 4; i++) {
            index = rand.nextInt(letter.length - 1);
            code = code + letter[index];
        }
        int num = rand.nextInt(10);
        code = code + num;
        System.out.println(code);
    }
}
