package stringPractice;

import java.util.Scanner;

public class learning01 {
    public static void main(String[] args) {
        String rightName="2950834262";
        String rightPassword="oajowvj";

        Scanner sc=new Scanner(System.in);
        System.out.println("请输入用户名:");
        String name=sc.next();
        System.out.println("请输入密码:");
        String password=sc.next();
        for(int i = 1;i <=3;i++)
        {

            if(name.equals(rightName) && password.equals(rightPassword))
            {
                System.out.println("登陆成功");
                break;
            }
            else{
                System.out.println("登陆失败，还剩下"+(3-i)+"次机会");
                System.out.println("请输入用户名:");
                name=sc.next();
                System.out.println("请输入密码:");
                password=sc.next();
            }
        }
    }

}
