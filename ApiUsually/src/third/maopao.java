package third;

import java.util.Random;

public class maopao {
    public static void main(String[] args) {
        int[] arr=new int[100000];
        Random rd=new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i]=rd.nextInt();
        }
        long before = System.currentTimeMillis();
        maoPaoSort(arr);
        long after = System.currentTimeMillis();
        //平均效率16838
        System.out.println(after - before);
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }
    }

    private static void maoPaoSort(int[] arr) {
        for(int i = 0; i< arr.length-1; i++){
            for(int j = 0; j< arr.length-1-i; j++){
                if(arr[j]> arr[j+1]){
                    int temp= arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
}
