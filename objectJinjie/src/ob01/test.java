package ob01;

import java.util.ArrayList;
import java.util.Scanner;

public class test {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入待加密的数据");
        String str = sc.next();
        String str2=RSAjiaMi.encryptionData(str);
    }
}
