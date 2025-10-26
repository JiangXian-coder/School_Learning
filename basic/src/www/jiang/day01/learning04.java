package www.jiang.day01;

public class learning04 {

    public static void main(String[] args) {
        int[] arr = {23,345,576,123,56};
        int in_num=56;

        System.out.println(printArr(arr));
    }

    public static int printArr(int[] arr){
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }

}
