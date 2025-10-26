package object;

import java.util.Scanner;

public class gameSkinTest {
    public static void main(String[] args) {
        gameSkin[] arr = new gameSkin[3];

        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < arr.length; i++) {
            gameSkin skin = new gameSkin();
            System.out.println("Enter the name of the skin");
            String name = sc.next();
            skin.setName(name);
            System.out.println("Enter the price of the skin");
            float price = sc.nextFloat();
            skin.setPrice(price);
            System.out.println("Enter the bank of the skin");
            int bank = sc.nextInt();
            skin.setBank(bank);

            arr[i] = skin;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].getName() + ", " + arr[i].getPrice() + ", " + arr[i].getBank());
        }
    }
}
