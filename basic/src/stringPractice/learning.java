package stringPractice;

import java.util.Scanner;

public class learning {
    public static void main(String[] args) {
        int acount=0;
        int Acount=0;
        int numCount=0;
        
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串:");
        String str = sc.next();
        for(int i = 0;i < str.length();i++){
            char ch = str.charAt(i);
            if(ch>='a' && ch <='z')
            {
                acount++;
            }
            else if(ch>='A' && ch<='Z')
            {
                Acount++;
            } else if (ch>='0' && ch<='9') {
                numCount++;
            }
        }
        System.out.println(acount);
        System.out.println(Acount);
        System.out.println(numCount);
    }
}
