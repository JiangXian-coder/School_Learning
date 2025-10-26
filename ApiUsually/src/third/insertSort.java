package third;

import java.util.Random;

public class insertSort {
    public static void main(String[] args) {
        int[] arr = new int[100000];
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt();
        }
        long before = System.currentTimeMillis();
        InsertSort(arr);
        long after = System.currentTimeMillis();
        //平均效率为1252

//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
        System.out.println(after - before);


    }

    private static void InsertSort(int[] arr) {
        //        插入排序，里面有冒泡排序的一点思想
//        第一步：找到无序那一块第一个数据的索引
        int startIndex = -1;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                startIndex = i + 1;
                break;
            }
        }
        System.out.println("index" + startIndex);
        //然后开始插入
//        循环的次数是有限的
        for (int i = startIndex; i < arr.length; i++) {
            int j = i;
//            arr[j] < arr[j - 1]表示无序中的第一个一直做交换行为，
//            只要碰见了比它大的就交换
            while (j > 0 && arr[j] < arr[j - 1]) {
                int temp = arr[j];
                arr[j] = arr[j - 1];
                arr[j - 1] = temp;
                j--;
            }
        }
    }
}
