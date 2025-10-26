package third;

import java.util.Arrays;
import java.util.Comparator;

public class lambda {
    public static void main(String[] args) {
        Integer[] integers = {1234, 1, 34, 124, 567, 12, 8793, 5, 43, 57};
//        lambda表达式，忽略new对象以及接口的部分，留下形参
//        形参后跟->箭头
        Arrays.sort(integers, (Integer o1, Integer o2) -> {
                    return o2 - o1;
                }
        );
        System.out.println(Arrays.toString(integers));

        String[] strings = {"爱看就看你", "as", "dfsg", "安居客城市·hi万八千·", "ssc", "wefwqf"};
        Arrays.sort(strings, (o1, o2) -> o2.length() - o1.length()
        );
        System.out.println(Arrays.toString(strings));
    }
}
