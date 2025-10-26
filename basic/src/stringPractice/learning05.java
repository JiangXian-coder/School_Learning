package stringPractice;

import java.util.Scanner;

public class learning05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an String: ");
        StringBuilder str = new StringBuilder(sc.next());
        String str1 = str.toString();
        String str2 = str.reverse().toString();
        if(str1.equals(str2))
        {
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }

    }
}
