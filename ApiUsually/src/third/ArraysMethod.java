package third;

import java.util.Arrays;
import java.util.Comparator;

public class ArraysMethod {
    public static void main(String[] args) {

        int[] arr = {6,2,4,3,23,5,67,34,56,89,12,434,5,2,34};
//        转化为字符串
        String string1 = Arrays.toString(arr);
        System.out.println(string1);
        //拷贝数组到新的数组中
        int[] ints = Arrays.copyOf(arr, 30);
        System.out.println(Arrays.toString(ints));
        //指定范围拷贝数组(包头不包尾)
        int[] ints2 = Arrays.copyOfRange(arr, 2, 6);
        System.out.println(Arrays.toString(ints2));
        //二分法查找指定的元素
        int i = Arrays.binarySearch(arr, 89);
        System.out.println(i);
        System.out.println("data"+arr[i]);
        //sort排序，默认是升序
        int[] ints3 = Arrays.copyOf(arr, arr.length);
        Integer[] integers = {234,34,12,23,567,67};
        Arrays.sort(ints3);
        System.out.println(Arrays.toString(ints3));
//        sort需要降序的话，需要写一个匿名内部类,而且需要把排序的数据转化为引用数据类型
//        o2-o1降序
//        o1-o2升序
        Arrays.sort(integers,new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2-o1;
            }
        });
        String string = Arrays.toString(integers);
        System.out.println(string);


    }
}
