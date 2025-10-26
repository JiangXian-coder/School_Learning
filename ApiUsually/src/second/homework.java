package second;

import java.util.ArrayList;
import java.util.Scanner;

public class homework {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.println("请输入一个整数:");
            String str = sc.nextLine();
            int number = Integer.parseInt(str);
            list.add(number);
            if(pass(list)){
                System.out.println("已经超出200了");
                break;
            }
        }
    }
    public static boolean pass(ArrayList<Integer> list){
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            int num = list.get(i);
            sum = sum + num;
        }
        if (sum>200){
            return true;
        }else {
            return false;
        }
    }
}
