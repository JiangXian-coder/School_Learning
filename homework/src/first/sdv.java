package first;

public class sdv {
    public static void main(String[] args) {
        int[] arr={25,48,16,24,17,69,41,25,78};
//        1
        int[] newArr=new int[arr.length];
        int i = arr.length-1;
        int j = 0;
        while(j<arr.length&&i>=0){
            newArr[j] = arr[i];
            i--;
            j++;
        }
        for (int i1 = 0; i1 < newArr.length; i1++) {
            System.out.println(newArr[i1]);
        }
//        2
        int newLeng=0;
        for (int i1 = 0; i1 < arr.length; i1++) {
            if (arr[i1]<36)
            {
                newLeng++;
            }
        }
        int[] newArr2=new int[newLeng];
        int index=0;
        for (int i1 = 0; i1 < arr.length; i1++) {
            if (arr[i1]<36)
            {
                newArr2[index]=arr[i1];
                index++;
            }
        }
        System.out.println("---------------------------------");
        System.out.println("---------------------------------");
        System.out.println("---------------------------------");
        for (int i1 = 0; i1 < newArr2.length; i1++) {
            System.out.println(newArr2[i1]);
        }

    }
}
