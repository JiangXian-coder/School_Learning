package first;

public class maopao {
    public static void main(String[] args) {

        int[] arr={12,23,4,91012,45,28,2335,5643,49,235,7844};

        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 0;j < arr.length-i-1;j++)
            {
                if (arr[j]<arr[j+1])
                {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
