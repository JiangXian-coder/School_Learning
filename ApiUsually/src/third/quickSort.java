package third;

import java.util.Random;

public class quickSort {
    public static void main(String[] args) {
        int[] arr = new int[100000];
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt();
        }

//        快速排序需要三个参数：1，数组。2，开始索引。3，结束索引。

        long before = System.currentTimeMillis();
        quickSort(arr,0,arr.length-1);
        long after = System.currentTimeMillis();
        System.out.println(after - before);
        //平均效率360
    }

    //        快速排序需要三个参数：1，数组。2，开始索引。3，结束索引。
    public static void quickSort(int[] arr,int start_i,int end_i){
        int start = start_i;
        int end = end_i;

//        递归退出条件
        if (start>end)
        {
            return;
        }

        //基准数,在循环时,小的数据要逐渐在基准数的左边，大的数据要逐渐在基准数的右边
        int number = arr[start];
        System.out.println("基准数："+number);
//        当start与end不相等时外循环才执行,外循环决定了基准数的归位
        while(start != end){
            //第一个内循环必须是end的移位，来找比基准数小的数
            while(true){
                if(start >= end || arr[end] < number){
                    break;
                }
                end--;
            }
            //第二个内循环必须是start的移位，来找比基准数大的数
            while(true){
                if(end <= start || arr[start] > number){
                    break;
                }
                start++;
            }
//            此时给基准数左边的大值与右边的小值换一个位置，
//            因为目标是基准数左边的数都是小的，右边的数都是大的
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
//        外循环结束后,给基准数归位，即把基准数与start和end索引相等的值交换
        //虽然也是交换，但是这是交换start_i,end_i范围内的第一个数字（基准数）
        int temp = arr[start];
        arr[start] = arr[start_i];
        arr[start_i] = temp;


//        最后运用递归，把剩下左右两部分的无序数组重新排列
//        左半部分
        quickSort(arr,start_i,start-1);
//        右半部分
        quickSort(arr,start+1,end_i);

    }
}
