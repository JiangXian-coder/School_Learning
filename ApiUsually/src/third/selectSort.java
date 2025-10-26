package third;

import java.util.Random;

public class selectSort {
    public static void main(String[] args) {
        int[] arr = new int[100000];
        Random r = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt();
        }
        long before = System.currentTimeMillis();
        selectSortMethod(arr);
        long after = System.currentTimeMillis();
        System.out.println(after - before);
        //平均效率15963

//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }
    }

    private static void selectSortMethod(int[] arr) {
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = i; j < arr.length; j++) {
                if(arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
}
